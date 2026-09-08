# Terraform Reference Guide

## Installation Info

- **Version:** Terraform v1.16.0
- **Platform:** windows_amd64
- **Installed on:** Windows 11 (C:\Users\VaibhavTiwari)

Check version anytime:
```
terraform --version
```

---

## Project: Terraform-aws-demo

### Project Structure

```
Terraform-aws-demo/
├── provider.tf        # AWS provider + region config
├── variables.tf       # Input variable declarations
├── main.tf            # S3 bucket + versioning resources
├── terraform.tfvars   # Actual variable values
└── outputs.tf         # Output values after apply
```

---

## Terraform Workflow (Full Lifecycle)

### 1. Initialize
Downloads the AWS provider plugin into `.terraform/` folder.
```
terraform init
```

### 2. Validate
Checks syntax of all `.tf` files — catches typos before planning.
```
terraform validate
```

### 3. Plan
Preview what will be created/changed/destroyed. Nothing is applied yet.
```
terraform plan
```

### 4. Apply
Actually creates the infrastructure in AWS. Asks for `yes` confirmation.
```
terraform apply
```
When prompted:
```
Do you want to perform these actions?
  Only 'yes' will be accepted to approve.

Enter a value: yes
```

### 5. Output
View output values defined in `outputs.tf`.
```
terraform output
```

### 6. Destroy
Removes all resources managed by this config. Asks for `yes` confirmation.
```
terraform destroy
```
When prompted:
```
Do you really want to destroy all resources?
  Only 'yes' will be accepted to confirm.

Enter a value: yes
```

> **Note:** Task 05 is in continuation with Task 04 — do NOT destroy until Task 05 is complete.

---

## Key Concepts Covered

| Concept | File | What it does |
|---|---|---|
| Provider | `provider.tf` | Connects Terraform to AWS API |
| Resource | `main.tf` | Defines infrastructure objects (S3 bucket) |
| Variable | `variables.tf` | Declares input parameters |
| tfvars | `terraform.tfvars` | Sets actual values for variables |
| Output | `outputs.tf` | Exposes values after apply |
| Versioning | `main.tf` | Production-style S3 versioning config |

---

## AWS Resource Created

- **Service:** S3 (Simple Storage Service)
- **Bucket name:** `prasunamba-demo-bucket-20260829`
- **Region:** `ap-south-2` (Hyderabad)
- **Owner tag:** Prasunamba
- **Versioning:** Enabled

---

## Useful Commands (Quick Reference)

```bash
terraform fmt          # Auto-format .tf files
terraform show         # Show current state
terraform state list   # List all managed resources
terraform graph        # Generate dependency graph
```

---

## Important Files Generated After Init/Apply

| File/Folder | Purpose |
|---|---|
| `.terraform/` | Provider plugins (do NOT commit) |
| `.terraform.lock.hcl` | Provider version lock file (commit this) |
| `terraform.tfstate` | Current infrastructure state (handle carefully) |
| `terraform.tfstate.backup` | Previous state backup |
