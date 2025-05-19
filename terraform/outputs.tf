output "app_server_public_ip_address" {
   value = azurerm_public_ip.pip.ip_address
}
output "gitlab_runner_public_ip_address" {
  value = azurerm_public_ip.gitlab_runner_pip.ip_address
}
