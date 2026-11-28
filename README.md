# Emergency Incident Response System


## Review 2 implementation

The business services validate JWTs independently, not only at API Gateway. Local shared JWT configuration is in each `application.properties`; replace it before deployment.

See:
- `docs/RBAC_PERMISSION_MATRIX.md`
- `docs/REVIEW2_REQUIREMENTS_CHECKLIST.md`
- `docs/EMAIL_VALIDATION_AND_NOTIFICATION.md`
- `docs/LOCAL_SETUP_GUIDE.md`

The services use these roles:
- `USER`: permitted read/create operations according to the service policy.
- `ADMIN`: administrative mutations and notification management.

Response Service and Reporting Service propagate the authenticated JWT to downstream services so their direct-service security does not break service-to-service calls.

Import the Postman collection in `postman/` for the Review 2 demonstration. Start services in the order documented in `docs/LOCAL_SETUP_GUIDE.md`. PostgreSQL, Eureka and valid Gmail app-password settings are required for a live end-to-end verification.
