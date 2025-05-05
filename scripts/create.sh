#!/bin/bash

# Load environment variables
echo "Loading .env file"
if [ -f ".env" ]; then
  source .env
else
  echo ".env file not found"
  exit 1
fi

# Function to create NSG rules
create_nsg_rules() {
  local nsg_name=$1
  echo "Configuring Network Security Group rules"

  # Allow HTTP
  az network nsg rule create \
    --resource-group "$RESOURCE_GROUP" \
    --nsg-name "$nsg_name" \
    --name allow-http \
    --priority 100 \
    --access Allow \
    --protocol Tcp \
    --direction Inbound \
    --source-address-prefixes '*' \
    --source-port-ranges '*' \
    --destination-port-ranges 80 \
    --output table

  # Allow HTTPS
  az network nsg rule create \
    --resource-group "$RESOURCE_GROUP" \
    --nsg-name "$nsg_name" \
    --name allow-https \
    --priority 110 \
    --access Allow \
    --protocol Tcp \
    --direction Inbound \
    --destination-port-ranges 443 \
    --output table

  # Allow SSH
  az network nsg rule create \
    --resource-group "$RESOURCE_GROUP" \
    --nsg-name "$nsg_name" \
    --name allow-ssh \
    --priority 120 \
    --access Allow \
    --protocol Tcp \
    --direction Inbound \
    --destination-port-ranges 22 \
    --output table

  # Deny all other inbound traffic
  az network nsg rule create \
    --resource-group "$RESOURCE_GROUP" \
    --nsg-name "$nsg_name" \
    --name deny-all \
    --priority 4096 \
    --access Deny \
    --protocol '*' \
    --direction Inbound \
    --source-address-prefixes '*' \
    --destination-port-ranges '*' \
    --output table
}

# Resource Group setup
echo "Checking if resource group exists"
if [ "$(az group exists -n "$RESOURCE_GROUP")" = true ]; then
  echo "Found resource group"
else
  echo "Creating resource group in West Europe"
  az group create -l westeurope -n "$RESOURCE_GROUP" \
    --tags "ContactEmail=$AZURE_CONTACT_EMAIL" \
    -o table
fi

# SSH Key setup
echo "Checking for SSH key"
if [ "$(az sshkey list --resource-group $RESOURCE_GROUP -o table --query "[?name=='$SSH_KEY']")" = "" ]; then
  echo "Creating new SSH key"
  az sshkey create -g $RESOURCE_GROUP -n $SSH_KEY \
    --public-key "$SSH_LOCATION" \
    -o table
else
  echo "SSH key already exists"
fi

# Network Security Group setup
echo "Configuring Network Security Group"
nsg_name="nsg-integration4-we-test"
if ! az network nsg show --resource-group "$RESOURCE_GROUP" --name "$nsg_name" -o none 2>/dev/null; then
  echo "Creating NSG with security rules"
  az network nsg create \
    --resource-group "$RESOURCE_GROUP" \
    --name "$nsg_name" \
    --tags "ContactEmail=$AZURE_CONTACT_EMAIL" \
    -o table

  create_nsg_rules "$nsg_name"
else
  echo "NSG already exists, verifying rules"
  create_nsg_rules "$nsg_name"
fi

# Virtual Machine setup
echo "Checking for virtual machine"
if [ "$(az vm list -d -o table --query "[?name=='$VM_NAME']")" = "" ]; then
  echo "Creating new VM with AlmaLinux image"

  # Create VM with cloud-init setup
  az vm create --name $VM_NAME \
    --resource-group "$RESOURCE_GROUP" \
    --size Standard_B1s \
    --image 'almalinux:almalinux-x86_64:9-gen2:latest' \
    --admin-username $SSH_USER \
    --public-ip-sku Standard \
    --public-ip-address pip-integration4-we-test \
    --storage-sku Standard_LRS \
    --os-disk-name osdisk-vm-integration4-we-test \
    --accelerated-networking false \
    --data-disk-delete-option delete \
    --os-disk-delete-option delete \
    --ssh-key-name $SSH_KEY \
    --nsg "$nsg_name" \
    --vnet-name vnet-integration4-we-test \
    --custom-data ./app-setup.sh \
    --tags "ContactEmail=$AZURE_CONTACT_EMAIL" \
    -o table

  echo "VM created successfully"

  # Get VM public IP
  vm_public_ip=$(az vm show \
    --resource-group $RESOURCE_GROUP \
    --name $VM_NAME \
    --show-details \
    --query publicIps \
    --output tsv)

  # Azure SQL Database setup
  echo "Creating Azure SQL Server"
  az sql server create \
    --resource-group "$RESOURCE_GROUP" \
    --name "$SQL_SERVER_NAME" \
    --location northeurope \
    --admin-user "$SQL_ADMIN_USER" \
    --admin-password "$SQL_ADMIN_PASSWORD" \
    --enable-public-network true \
    --output table

  # Configure SQL firewall rules
  echo "Configuring SQL Server firewall"
  az sql server firewall-rule create \
    --resource-group "$RESOURCE_GROUP" \
    --server "$SQL_SERVER_NAME" \
    --name allow-app-server \
    --start-ip-address "$vm_public_ip" \
    --end-ip-address "$vm_public_ip" \
    --output table

  # Create free tier database
  echo "Creating free tier SQL database"
  az sql db create \
    --resource-group "$RESOURCE_GROUP" \
    --server "$SQL_SERVER_NAME" \
    --name "$SQL_DB_NAME" \
    --edition GeneralPurpose \
    --compute-model Serverless \
    --family Gen5 \
    --capacity 2 \
    --output table

else
  echo "VM already exists"
fi
az network nsg rule list --resource-group "$RESOURCE_GROUP" --nsg-name "$nsg_name" -o table

echo "Infrastructure deployment completed successfully"