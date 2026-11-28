# Postman Review 2 guide

Import `postman/Emergency_Incident_Response_Review2.postman_collection.json` and its environment. Login as the bootstrap administrator and save `adminToken`; sign up and login as a normal user and save `userToken`. The collection includes direct RBAC assertions: a USER receives 403 for user management, resource creation, response assignment, notification retry, report creation, and location mutation. Invalid email tests expect 400; duplicate registration expects 409.
