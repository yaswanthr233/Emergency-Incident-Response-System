
variable "owner_id" {
  description = "Render workspace ID"
  type        = string
  default     = "tea-d7nquaaqqhas7383icb0"
}

variable "repo_url" {
  description = "GitHub repository URL"
  type        = string
  default     = "https://github.com/yaswanthr233/Emergency-Incident-Response-System.git"
}

variable "branch" {
  description = "GitHub deployment branch"
  type        = string
  default     = "main"
}

variable "region" {
  description = "Render deployment region"
  type        = string
  default     = "singapore"
}

variable "service_plan" {
  description = "Free Render web service plan"
  type        = string
  default     = "free"
}

