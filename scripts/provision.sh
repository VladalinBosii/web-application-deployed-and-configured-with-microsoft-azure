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

