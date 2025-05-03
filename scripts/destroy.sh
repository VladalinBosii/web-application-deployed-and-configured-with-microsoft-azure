#!/bin/bash

echo "Loading .env file"
if [ -f "../.env" ]; then
  source ../.env
else
  echo ".env file not found"
  exit 1
fi

echo "Deleting resource group $RESOURCE_GROUP..."
az group delete --name "$RESOURCE_GROUP" --yes --no-wait
echo "Resource group $RESOURCE_GROUP deletion initiated. This may take several minutes."

# Delete Network Watcher resource group (if exists)
NW_RG="NetworkWatcherRG"
if [ "$(az group exists --name $NW_RG)" = true ]; then
    echo "Deleting Network Watcher resource group..."
    az group delete --name $NW_RG --yes --no-wait
    echo "Network Watcher resource group deletion initiated."
else
    echo "Network Watcher resource group not found - skipping"
fi