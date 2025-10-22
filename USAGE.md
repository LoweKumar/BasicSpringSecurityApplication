Usage notes:

- Register a user:
  POST /api/auth/register
  {
    "email": "admin@example.com",
    "password": "password",
    "firstName": "Admin",
    "lastName": "User",
    "role": "ROLE_ADMIN"   // Optional, default ROLE_CUSTOMER
  }

- Login / validate credentials:
  Send HTTP Basic Auth headers for subsequent requests.
  Endpoints protected by Basic Auth:
    GET /api/videos
    POST /api/videos (ADMIN only)
    PUT /api/videos/{id} (ADMIN only)
    DELETE /api/videos/{id} (ADMIN only)

Example curl to list videos (after registering a user):
  curl -u user@example.com:password http://localhost:8080/api/videos
