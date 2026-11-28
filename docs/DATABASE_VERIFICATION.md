# Database verification

Hibernate remains on `ddl-auto=update`; no databases, tables, or records are dropped. The legacy `users.active` field is nullable so old NULL values remain valid and are treated as active in application logic. New users persist as active.

Verify schemas after startup: `users` has unique email; `notifications` includes `response_id`, `subject`, `error_message`, `sent_at`, `retry_count`, and a `TEXT` message; resource and response rows use their existing service-local tables. Services communicate through HTTP/Eureka and never access another service's tables.
