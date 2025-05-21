#!/bin/bash

echo "Deleting resource group rg-integration4-we..."
az group delete --name "rg-integration4-we" --yes --no-wait
echo "Resource group "rg-integration4-we" deletion initiated. This may take several minutes."

# Delete Network Watcher resource group (if exists)
NW_RG="NetworkWatcherRG"
if [ "$(az group exists --name $NW_RG)" = true ]; then
    echo "Deleting Network Watcher resource group..."
    az group delete --name $NW_RG --yes --no-wait
    echo "Network Watcher resource group deletion initiated."
else
    echo "Network Watcher resource group not found - skipping"
fi
