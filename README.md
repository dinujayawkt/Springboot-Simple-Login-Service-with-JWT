# Demo - Spring Boot JWT Authentication API

A minimal Spring Boot application that provides a login endpoint and returns a JWT token for valid users.

## Tech Stack

- Java 17
- Spring Boot 4.0.5
- Spring Security
- Spring Data JPA
- MySQL
- JJWT (JSON Web Token)
- Gradle

## Project Structure

```text
src/main/java/com/example/demo/
  config/       # Security configuration
  controller/   # REST controllers
  entity/       # JPA entities
  model/        # Request/response models
  repository/   # Spring Data repositories
  security/     # JWT utility and filter
  service/      # Business logic
```

## Prerequisites

- JDK 17
- MySQL (running locally)
- Gradle wrapper (already included)

## Configuration

Update `src/main/resources/application.properties` as needed:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/demo_db
spring.datasource.username=root
spring.datasource.password=12345

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

jwt.secret=my-very-strong-secret-key-1234567890
jwt.expiration=3600000
```

## Run the Application

Windows (PowerShell/CMD):

```powershell
.\gradlew.bat bootRun
```

macOS/Linux:

```bash
./gradlew bootRun
```

By default, the app runs on:

- `http://localhost:8080`

## Run Tests

Windows:

```powershell
.\gradlew.bat test
```

macOS/Linux:

```bash
./gradlew test
```

## API

### Login

- Method: `POST`
- URL: `/auth/login`
- Full URL: `http://localhost:8080/auth/login`
- Request body:

```json
{
  "username": "your-username",
  "password": "your-password"
}
```

- Success response: JWT token as plain string
- Error responses:
  - `404 Not Found` when user does not exist
  - `401 Unauthorized` when password is invalid

Example with curl:

```bash
curl -X POST http://localhost:8080/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"admin123"}'
```

## Notes

- Users are stored in the `User` entity/table (`id`, `username`, `password`).
- Passwords are currently compared as plain text (no hashing).
- JWT filter validates `Authorization: Bearer <token>` when provided.
- Current security config permits all endpoints (`anyRequest().permitAll()`).

## Build Artifact

To build a jar:

```bash
./gradlew build
```

Generated artifact location:

- `build/libs/`
