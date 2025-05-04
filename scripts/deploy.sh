#!/bin/bash

set -euo pipefail

echo "Loading environment variables..."
if [ -f ".env" ]; then
  source .env
else
  echo ".env file not found!"
  exit 1
fi

# Check if JAR file exists
if [ ! -f "build/libs/$ARTIFACT_NAME" ]; then
  echo "JAR file build/libs/$ARTIFACT_NAME not found!"
  exit 1
fi

# Upload JAR to VM
echo "Uploading JAR to $VM_IP..."
scp "build/libs/$ARTIFACT_NAME" "$SSH_USER@$VM_IP:/tmp/$ARTIFACT_NAME"

# Generate systemd service file from template
TEMPLATE_PATH="scripts/systemd/$APP_NAME.service"
SERVICE_FILE_PATH="/tmp/$APP_NAME.service"

if [ ! -f "$TEMPLATE_PATH" ]; then
  echo "Template service file not found at $TEMPLATE_PATH"
  exit 1
fi

echo "Generating systemd service file from template..."
sed \
  -e "s|{{SSH_USER}}|$SSH_USER|g" \
  -e "s|{{APP_DIR}}|$APP_DIR|g" \
  "$TEMPLATE_PATH" > "$SERVICE_FILE_PATH"

# Calculate hash of local service file. This part is done so that the systemd file on the remote VM is
# not replaced everytime by a new one, but only if some changes occurred
LOCAL_HASH=$(sha256sum "$SERVICE_FILE_PATH" | awk '{print $1}')
echo "Local service file hash: $LOCAL_HASH"

# Get hash of remote service file
REMOTE_HASH=$(ssh "$SSH_USER@$VM_IP" "
  if [ -f /etc/systemd/system/$APP_NAME.service ]; then
    sha256sum /etc/systemd/system/$APP_NAME.service | awk '{print \$1}'
  else
    echo 'none'
  fi
")
echo "Remote service file hash: $REMOTE_HASH"

# Upload systemd file only if changed
if [ "$LOCAL_HASH" != "$REMOTE_HASH" ]; then
  echo "Service file changed or missing. Uploading..."
  scp "$SERVICE_FILE_PATH" "$SSH_USER@$VM_IP:/tmp/$APP_NAME.service"
  ssh "$SSH_USER@$VM_IP" bash <<EOF
    echo "Installing new systemd service..."
    sudo mv /tmp/$APP_NAME.service /etc/systemd/system/$APP_NAME.service
    sudo chcon -t systemd_unit_file_t /etc/systemd/system/$APP_NAME.service
    sudo chown root:root /etc/systemd/system/$APP_NAME.service
    sudo systemctl daemon-reload
    sudo systemctl enable '$APP_NAME.service'
EOF
else
  echo "Service file unchanged. Skipping systemd update."
fi

# Move JAR into place and restart the  systemd service
ssh "$SSH_USER@$VM_IP" bash <<EOF
  echo "Creating app directory at $APP_DIR..."
  sudo mkdir -p "$APP_DIR"
  echo "Deploying new JAR..."
  sudo mv /tmp/$ARTIFACT_NAME "$APP_DIR/app.jar"
  sudo chown -R "$SSH_USER:$SSH_USER" "$APP_DIR"
  sudo chmod +x "$APP_DIR/app.jar"
  echo "Restarting the application..."
  sudo systemctl restart "$APP_NAME.service"
  echo "Deployment complete."
EOF

echo "Deployment finished successfully."

