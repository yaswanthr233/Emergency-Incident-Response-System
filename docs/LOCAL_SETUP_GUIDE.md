# Local STS setup (macOS / Java 25)

The applications compile for Java 17 and can run on the installed Java 25 runtime. Import each service as an existing Maven project in STS. Ensure PostgreSQL is running, with the seven configured databases and `postgres` credentials from the service property files.

Start in this order: `eureka-project` (8761), UserService (8085), incident-service (8081), ResourceService (8082), NotificationService (8084), ResponseService (8083), ReportingService (8086), LocationService 2 (8087), then ApiGateway (8080).

Use `admin@emergency.local` and the configured bootstrap password for the first local admin login. Change both before any non-local run. Use all public requests through `http://localhost:8080`; direct service endpoints must also require the same bearer token.
