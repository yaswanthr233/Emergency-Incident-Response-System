# Review 2 – RBAC change log

## Changes made in this continuation

1. Added Spring Security and OAuth2 Resource Server dependencies to Incident, Resource, Response, Notification and Reporting services.
2. Added stateless HS256 JWT decoder configuration to each service, using `${JWT_SECRET}` through `jwt.secret`.
3. Added role extraction from the JWT `role` claim, normalizing `ROLE_ADMIN` and `ADMIN` to `ROLE_ADMIN`; other/missing roles resolve to USER.
4. Applied endpoint authorization rules:
   - Incident: USER/ADMIN reads and create; ADMIN status update and delete.
   - Resource: USER/ADMIN reads; ADMIN mutations and allocation/release.
   - Response: USER/ADMIN reads; ADMIN create/update/delete.
   - Notification: USER/ADMIN own-notification endpoint; ADMIN notification administration.
   - Reporting: USER/ADMIN reads and report creation; ADMIN update/delete.
5. Updated Response Service to propagate the authenticated bearer token to Incident, Resource and Notification downstream calls.
6. Updated Reporting Service to propagate the authenticated bearer token when reading live incidents.
7. Updated Notification Service `/notifications/my` to derive the recipient from the authenticated JWT principal.

## Not changed

- No API path was intentionally renamed.
- No database schema was intentionally changed by this RBAC continuation.
- Existing Gateway and User Service implementations were preserved.
- Existing Location Service security configuration was preserved.

## Verification

- Maven POM files parse as valid XML.
- Full Maven compile/test could not be run in this environment because Maven Wrapper could not download Maven 3.10.0 (network unavailable).
- PostgreSQL, Eureka and SMTP live tests were not run here.
- Treat this as source implementation awaiting local build and runtime verification, not as a claim of production readiness.
