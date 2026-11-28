# Testing and verification report

## Scope and architecture

The Emergency Incident Response System contains nine independently built Spring Boot modules:

| Module | Port | Responsibility |
| --- | ---: | --- |
| `eureka-project` | 8761 | Eureka service discovery server |
| `ApiGateway` | 8080 | Gateway routing and JWT enforcement |
| `incident-service` | 8081 | Incident lifecycle management |
| `ResourceService` | 8082 | Emergency resource inventory and allocation |
| `ResponseService` | 8083 | Response assignment and downstream coordination |
| `NotificationService` | 8084 | Notification persistence and email delivery |
| `UserService` | 8085 | Registration, login, roles, and JWT issuance |
| `ReportingService` | 8086 | Stored reports and incident reporting client |
| `LocationService 2` | 8087 | Resource and incident location records |

The services use PostgreSQL, Eureka, Spring Security/JWT, Spring Data JPA and Maven. Existing service ports, database names, routes, and business API shapes were retained.

## Initial audit

* Confirmed all nine modules, their POMs, runtime properties, controllers, services, entities, repositories, and existing test classes.
* Found unresolved Git conflict markers in `ApiGateway`, `eureka-project`, `ResourceService`, `ResponseService`, `ReportingService`, and `LocationService 2`.
* Resolved each marker by retaining the more complete implementation: validation, load-balanced URLs, configurable JWT verification, role protection, resource allocation/release, response notification/compensation, and not-found behaviour.
* Removed `UserService/src/main/java/com/klu/PositiveNegativeTests.java`. It was a superficial JUnit class in production source, so it could cause production compilation to depend on test libraries and did not exercise application behaviour.
* A final source/configuration scan found no remaining merge-conflict marker lines.

## Test coverage added or retained

| Module | Tests | What is verified |
| --- | --- | --- |
| Eureka | Existing context test | Server context is available for local execution; live registration requires a running client/service environment. |
| API Gateway | `JwtGatewayFilterTest` | Public login bypass, missing/malformed/expired JWT rejection, role restriction, verified identity header forwarding, and ADMIN access. |
| Incident | `IncidentServiceUnitTest` | Creation with default status, retrieval/not-found, update, and safe non-existent deletion. |
| Resource | `ResourceServiceUnitTest` | Allocation, release, unavailable allocation rejection, and negative quantity rejection. |
| Response | `ResponseServiceUnitTest` | Existing/missing retrieval and update behaviour; live incident/resource/notification calls require running dependencies. |
| Notification | `NotificationServiceUnitTest` | Successful mocked email delivery and mail-configuration failure without sending a real email. |
| User | `UserServiceApplicationTests` | Email normalization, duplicate rejection, BCrypt-backed login, JWT issuance/validation, and public signup role hardening. |
| Reporting | `ReportServiceUnitTest` | Summary calculations, update, and missing-report handling. |
| Location | `LocationServiceUnitTest` | Update/not-found and safe deletion semantics. |

All new service tests use mocked repositories or mail infrastructure; no test sends real email or mutates a PostgreSQL database.

## Executed results

### Compilation

Command pattern used for every module:

```bash
mvn -Dmaven.repo.local=/private/tmp/soa-m2 -DskipTests compile
```

| Module | Result |
| --- | --- |
| Eureka, API Gateway, Incident, Resource, Response, Notification, User, Reporting, Location | `BUILD SUCCESS` |

### Automated tests

The following focused suite was executed successfully:

```bash
cd ApiGateway && mvn -Dmaven.repo.local=/private/tmp/soa-m2 -Dtest=JwtGatewayFilterTest test
cd ../incident-service && mvn -Dmaven.repo.local=/private/tmp/soa-m2 -Dtest=IncidentServiceUnitTest test
cd ../ResourceService && mvn -Dmaven.repo.local=/private/tmp/soa-m2 -Dtest=ResourceServiceUnitTest test
cd ../ResponseService && mvn -Dmaven.repo.local=/private/tmp/soa-m2 -Dtest=ResponseServiceUnitTest test
cd ../NotificationService && mvn -Dmaven.repo.local=/private/tmp/soa-m2 -Dtest=NotificationServiceUnitTest test
cd ../UserService && mvn -Dmaven.repo.local=/private/tmp/soa-m2 -Dtest=UserServiceApplicationTests test
cd ../ReportingService && mvn -Dmaven.repo.local=/private/tmp/soa-m2 -Dtest=ReportServiceUnitTest test
cd "../LocationService 2" && mvn -Dmaven.repo.local=/private/tmp/soa-m2 -Dtest=LocationServiceUnitTest test
```

Results: **20 passed, 0 failed, 0 errors, 0 skipped**.

## Integration results and limitations

No live end-to-end workflow is claimed as passed. Full `@SpringBootTest` classes and ResponseService integration require the configured PostgreSQL databases, Eureka, and downstream services. Those external systems were not started or modified during this verification, in order to avoid destructive operations against local data.

Once local dependencies are running, demonstrate these workflows:

1. Register a user, log in, and use the returned bearer JWT through the gateway.
2. Create, retrieve, update status/details, and delete an incident.
3. Create a resource, allocate it through `PUT /resources/{id}/allocate`, then release it.
4. Create a response with valid incident/resource IDs and observe resource allocation and notification persistence.
5. Query reporting endpoints while IncidentService is registered in Eureka.

The checked-in runtime configuration contains local database/mail values and JWT material. Treat all existing credential-like values as local secrets and rotate them before any shared or production environment; no secret values are reproduced here.

## Running in Spring Tool Suite

1. Import each folder as an **Existing Maven Project**.
2. Ensure Java 17 is selected for all modules, then use **Maven > Update Project**.
3. Start PostgreSQL and create the databases named in each module's `src/main/resources/application.properties`; do not use production databases for tests.
4. Start `eureka-project`, then the remaining modules in port order.
5. For a focused test, right-click its class under `src/test/java` and choose **Run As > JUnit Test**.
6. For the full module suite, use **Run As > Maven test** only after a safe test database/profile has been configured for context tests.

## Running with Maven

From a module directory:

```bash
mvn clean test
```

For the isolated, database-safe tests listed above, use the `-Dtest=...` commands in the automated-tests section. Test reports are written to `target/surefire-reports`.

## Lecturer demonstration

Show the green Surefire XML reports for the seven focused modules, then run the API Gateway JWT test and demonstrate its missing-token/expired-token/USER-role negative cases. Next run the Incident, Resource, Notification, User, Reporting, and Location tests. Finally, with a dedicated local PostgreSQL setup and all services running, use the Postman collection in `postman/` to demonstrate the five live workflows above. This cleanly separates verified unit/security behaviour from environment-dependent distributed testing.
