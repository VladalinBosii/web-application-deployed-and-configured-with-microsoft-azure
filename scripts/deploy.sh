#!/bin/bash
set -ex
source .env
cd terraform
tofu init
export TF_VAR_subscription_id=$(az account show --query id -o tsv)
tofu apply --auto-approve
APP_IP=$(tofu output -raw app_server_public_ip_address)
RUNNER_IP=$(tofu output -raw gitlab_runner_public_ip_address)
until ssh -o StrictHostKeyChecking=no -i ~/.ssh/azure_key_4096 azureuser@$APP_IP 'echo SSH READY'; do
  sleep 5
done
until ssh -o StrictHostKeyChecking=no -i ~/.ssh/azure_key_4096 azureuser@$RUNNER_IP 'echo SSH READY'; do
  sleep 5
done
cd ../ansible/
cat > inventory.ini <<EOF
[gitlabrunner]
gitlabrunner ansible_host=${RUNNER_IP} duckdns_domain=int4team12runner

[appserver]
appserver ansible_host=${APP_IP} duckdns_domain=int4team12server

[all:vars]
ansible_user=azureuser
ansible_ssh_private_key_file=~/.ssh/azure_key_4096
EOF
ansible-playbook -i inventory.ini playbook.yml -vvv
