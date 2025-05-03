#!/bin/bash

echo "Loading .env file"
if [ -f "../.env" ]; then
  source ../.env
else
  echo ".env file not found"
  exit 1
fi

echo "Checking if resource group exists"

if [ "$(az group exists -n "$RESOURCE_GROUP")" = true ]
then
    echo "Found resource group"
else
    echo "The resource group does not exist, we have to create it in west Europe"
    az group create -l westeurope -n "$RESOURCE_GROUP" --tags "ContactEmail=$AZURE_CONTACT_EMAIL" -o table
    echo "Created resource group"
fi

echo "Checking if you have an ssh key"

if [ "$(az sshkey list --resource-group $RESOURCE_GROUP -o table --query "[?name=='$SSH_KEY']")" = "" ];
then 
  echo "No ssh key was found, we will make one now"
  az sshkey create -g $RESOURCE_GROUP -n $SSH_KEY --public-key $SSH_LOCATION
else 
  echo "Found the ssh key"
fi

echo "Checking if virtual machine exists"

if [ "$(az vm list -d -o table --query "[?name=='$VM_NAME']")" = "" ];
then
    echo "No VM was found. We will create one now"
    az vm create --name $VM_NAME \
    --resource-group "$RESOURCE_GROUP" \
    --size Standard_B1ls \
    --accept-term \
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
    --nsg nsg-integration4-we-test \
    --vnet-name vnet-integration4-we-test \
    --tags "ContactEmail=$AZURE_CONTACT_EMAIL"

    echo "Created the vm"

else
    echo "VM was found."
fi

