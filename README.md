# Video Rental API (Spring Boot)

This is a simple RESTful API for an online video rental system.

## Features
- User registration with BCrypt password hashing.
- Authentication via HTTP Basic Auth.
- Roles: CUSTOMER (default) and ADMIN.
- Video management: create/update/delete (ADMIN only); list videos (authenticated users).
- MySQL persistence (JPA/Hibernate).

## How to run
1. Configure MySQL in `src/main/resources/application.properties`.
2. Build:
   ```
   mvn clean package
   ```
3. Run:
   ```
   java -jar target/video-rental-api-0.0.1-SNAPSHOT.jar
   ```

For quick testing you can switch to H2 by updating `application.properties` (instructions in file).

Endpoints:
- POST /api/auth/register  — register new user (public)
- GET  /api/auth/login     — returns authenticated user (requires Basic Auth)
- GET  /api/videos         — list videos (authenticated users)
- POST /api/videos         — create video (ADMIN)
- PUT  /api/videos/{id}    — update video (ADMIN)
- DELETE /api/videos/{id} — delete video (ADMIN)

