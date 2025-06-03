variable "resource_group_name" {
    default = "rg-integration4-we"
}
    
variable "location" {
    default = "West Europe"
}
  
variable "vm_name" {
    default = "vm-integration4-we"
}
  
variable "vm_size" {
    default = "Standard_B2ms"
}

variable "admin_username" {
    default = "azureuser"
}
   
variable "public_key_path" {
    default = "~/.ssh/azure_key_4096.pub"
}

variable "subscription_id" {
  description = "Azure Subscription ID"
  type        = string
}