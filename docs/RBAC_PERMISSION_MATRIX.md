# RBAC permission matrix

All service ports validate the same HS256 JWT; the gateway is an additional boundary, not the only one. JWTs carry `role` as `USER` or `ADMIN`, converted to Spring `ROLE_USER` and `ROLE_ADMIN` authorities.

| API area | USER | ADMIN |
|---|---|---|
| `/auth/signup`, `/auth/login` | public | public |
| `/auth/me` | own profile | own profile |
| `/auth/users/**` | denied | allowed |
| Incident create/read | allowed | allowed |
| Incident update/status/delete | denied | allowed |
| Resource read | allowed | allowed |
| Resource create/update/delete/allocate/release | denied | allowed |
| Response read | allowed | allowed |
| Response create/update/delete | denied | allowed |
| `/notifications/my` | own recipient only | own recipient only |
| Other notification operations | denied | allowed |
| Report read | allowed | allowed |
| Report create/update/delete | denied | allowed |
| Location read | allowed | allowed |
| Location create/update/delete | denied | allowed |

Public signup ignores any supplied `role` and always persists `USER`. The admin bootstrap runner creates the configured administrator only when its normalized email does not already exist.
