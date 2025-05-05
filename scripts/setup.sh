#!/bin/bash


#This does not work yet
# ====== USER CONFIGURATION ======
source .env

VM_IP=$(az vm show --resource-group "$RESOURCE_GROUP" --name "$VM_NAME" --show-details --query "publicIps" -o tsv)
DUCKDNS_SUBDOMAIN=radu-matei-enciu    # e.g., mytestapp
DUCKDNS_TOKEN=0efa3fe7-2df9-4861-9d6c-3817678d3703
DOMAIN="$DUCKDNS_SUBDOMAIN.duckdns.org"
SSH_KEY_PATH="$HOME/.ssh/azure_key_4096"


# ====== SSH FUNCTION ======
run_ssh() {
  ssh -i "$SSH_KEY_PATH" "$SSH_USER@$VM_IP" "$1"
}

echo "[+] Installing packages on VM"
run_ssh "
  sudo dnf install -y java-21-openjdk firewalld epel-release &&
  sudo dnf install -y nginx certbot python3-certbot-nginx &&
  sudo systemctl enable --now firewalld &&
  sudo firewall-cmd --permanent --add-service=http &&
  sudo firewall-cmd --permanent --add-service=https &&
  sudo firewall-cmd --reload &&
  sudo systemctl enable --now nginx
"

echo "[+] Updating DuckDNS with current public IP"
curl "https://www.duckdns.org/update?domains=$DUCKDNS_SUBDOMAIN&token=$DUCKDNS_TOKEN&ip=$VM_IP"

echo "[+] Configuring automatic DuckDNS updates on VM"
run_ssh "
  echo -e '#!/bin/bash\nurl=\"https://www.duckdns.org/update?domains=$DUCKDNS_SUBDOMAIN&token=$DUCKDNS_TOKEN&ip=\"\ncurl -s \$url' | sudo tee /usr/local/bin/duckdns.sh &&
  sudo chmod +x /usr/local/bin/duckdns.sh &&
  echo -e '[Unit]\nDescription=DuckDNS Update Service\n\n[Service]\nType=simple\nExecStart=/usr/local/bin/duckdns.sh\n\n[Install]\nWantedBy=multi-user.target' | sudo tee /etc/systemd/system/duckdns.service &&
  sudo systemctl daemon-reexec &&
  sudo systemctl enable --now duckdns.service
"

echo "[+] Creating basic NGINX server config"
run_ssh "
  echo '
server {
    listen 80;
    server_name $DOMAIN;

    location / {
        return 301 https://\$host\$request_uri;
    }
}
' | sudo tee /etc/nginx/conf.d/$DUCKDNS_SUBDOMAIN.conf &&
  sudo nginx -t && sudo systemctl reload nginx
"

echo "[+] Requesting Let\'s Encrypt SSL cert for $DOMAIN"
run_ssh "
  sudo certbot --nginx -d $DOMAIN --non-interactive --agree-tos -m enciuradumatei@gmail.com &&
  sudo systemctl reload nginx
"

echo "[✔] Setup complete. Access your app via: https://$DOMAIN"
