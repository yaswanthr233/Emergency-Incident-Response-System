# Email validation and notification delivery

User registration uses `@NotBlank`, `@Email`, normalization (`trim().toLowerCase()`), repository duplicate checks, and the database unique constraint. Invalid input is a 400; duplicate registration is a 409.

Response recipient addresses are required and validated by Bean Validation before resource allocation. Notification recipients are normalized and syntax-checked before SMTP. An invalid direct notification is persisted as `FAILED` with a safe failure reason and the API returns 400. `@Email` validates address syntax only; it does not prove that an inbox exists.

Notification history includes incident/response references, recipient, subject, a PostgreSQL `TEXT` message, status, failure reason, `sentAt`, and `retryCount`. SMTP success alone changes a record to `SENT`. Only failed records can be resent, and each retry increments `retryCount`.

Replace the clearly marked Gmail address and app-password placeholders in `NotificationService/src/main/resources/application.properties` before testing real delivery. Do not use a normal Gmail password.
