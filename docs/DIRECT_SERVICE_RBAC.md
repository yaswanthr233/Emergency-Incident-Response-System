# Direct-service JWT and RBAC implementation

## Scope

The five previously unprotected services now have Spring Security OAuth2 Resource Server configuration:
- Incident Service
- Resource Service
- Response Service
- Notification Service
- Reporting Service

Each validates the bearer JWT independently using the shared `JWT_SECRET` and HS256. The secret must be the same value used by User Service and API Gateway and must be at least 32 UTF-8 bytes.

## Authorization policy

| Service | USER | ADMIN |
|---|---|---|
| Incident | GET and POST | All incident operations |
| Resource | GET | Create, update, delete, allocate and release |
| Response | GET | Create, update and delete |
| Notification | GET `/notifications/my` only | Other notification management and resend APIs |
| Reporting | GET and POST | All report operations |

Location Service already had OAuth2 Resource Server security in the uploaded project. Its decoder uses `JWT_SECRET` and HS256; its existing role rules remain in place.

## Inter-service JWT propagation

Response Service forwards the currently authenticated JWT when it calls Incident Service, Resource Service and Notification Service. This is required because downstream services now validate tokens independently. Reporting Service likewise forwards the authenticated JWT when it retrieves live incident data.

The Notification Service `/notifications/my` endpoint now obtains the recipient identity from Spring Security's authenticated JWT principal rather than trusting a caller-supplied `X-Authenticated-User` header.

## Important operational requirements

Set the same `JWT_SECRET` environment variable for:
- User Service
- API Gateway
- Incident Service
- Resource Service
- Response Service
- Notification Service
- Reporting Service
- Location Service

Start Eureka and the downstream services before exercising inter-service workflows.

## Verification limitation

This workspace does not have Maven installed, and the Maven Wrapper attempted to download Maven 3.10.0 from Maven Central but network access was unavailable. Therefore the modified services could not be compiled or run in this environment. The POM XML files were parsed successfully, but runtime behavior must be verified on the development machine with Maven and the configured database/Eureka environment.
