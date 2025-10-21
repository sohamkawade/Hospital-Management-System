# 🏥 Hospital Management System (HMS)

A Spring Boot 3 REST API for managing hospital workflows including patients, doctors, appointments, and insurance. Implements JWT authentication, OAuth2 login (Google/GitHub/Twitter), layered architecture, DTO mapping, global error handling, and MySQL persistence.

## 🌟 Features

- **Authentication & Security**: JWT-based auth, OAuth2 login, role-based access control, CORS
- **Patient Management**: Profiles, insurance association, auditing timestamps
- **Appointments**: Create, list, and manage patient appointments
- **Insurance**: Assign/disassociate patient insurance
- **Data Layer**: JPA entities with relationships, constraints, indexes, pagination
- **Best Practices**: DTO pattern, ModelMapper, global exception handling, tests

## 🏗️ Tech Stack

- **Backend**: Java 17, Spring Boot 3.5.6, Spring Web, Spring Data JPA
- **Security**: Spring Security, JWT (jjwt), OAuth2 Client
- **Database**: MySQL, Hibernate/JPA
- **Build**: Maven, `mvnw`/`mvnw.cmd`
- **Utilities**: Lombok, ModelMapper
- **Testing**: Spring Boot Test, JUnit 5

## 🚀 Quick Start

### Prerequisites
- Java 17+
- Maven 3.9+ (or bundled wrapper `mvnw`/`mvnw.cmd`)
- MySQL 8+
- Git

### 1) Clone
```bash
git clone <repository-url>
cd hospitalManagementSystem
```

### 2) Database Setup (MySQL)
Create a database and user (example):
```sql
CREATE DATABASE hms_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
CREATE USER 'hms_user'@'%' IDENTIFIED BY 'strong_password_here';
GRANT ALL PRIVILEGES ON hms_db.* TO 'hms_user'@'%';
FLUSH PRIVILEGES;
```

### 3) Configuration
Do NOT commit real secrets. This repo ignores `application*.yml|properties`. Create a local config:

`src/main/resources/application.yml` (local-only)
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/hms_db
    username: hms_user
    password: strong_password_here
    driver-class-name: com.mysql.cj.jdbc.Driver
  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true
    properties:
      hibernate:
        format_sql: true
  security:
    oauth2:
      client:
        registration:
          google:
            client-id: your_google_client_id
            client-secret: your_google_client_secret
          github:
            client-id: your_github_client_id
            client-secret: your_github_client_secret
        provider:
          twitter:
            authorization-uri: https://twitter.com/i/oauth2/authorize
            token-uri: https://api.twitter.com/2/oauth2/token
            user-info-uri: https://api.twitter.com/2/users/me
            user-name-attribute: id

app:
  jwt:
    secret: change_this_jwt_secret
    expirationMs: 86400000
```

For documentation/onboarding, you can keep an example file in Git:

`src/main/resources/application-example.yml`
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/hms_db
    username: your_user
    password: your_password
```

### 4) Run
- Windows PowerShell:
```powershell
./mvnw.cmd spring-boot:run
```
- macOS/Linux:
```bash
./mvnw spring-boot:run
```

- Default port: `http://localhost:8080`
- OAuth2 login page: `http://localhost:8080/login.html`

## 🔐 Security Overview
- **JWT**: Stateless auth for `/api/**` endpoints via `JwtAuthFilter`
- **OAuth2**: Social login (Google/GitHub/Twitter) via Spring OAuth2 Client
- **RBAC**: Method-level security enabled (`@EnableMethodSecurity`), URL rules in `WebSecurityConfig`
- **CORS**: Configured to allow cross-origin requests during development

## 📚 API Overview (selected)

- **Auth**: `/api/auth/**`
- **Patients**: `/api/patients/**`
  - `POST /api/patients/appointments` – Create appointment for current user
  - `GET /api/patients/appointments` – List current user's appointments
  - `GET /api/patients/profile` – Get current user's patient profile
  - `GET /api/patients/insurance` – Get current user's insurance
  - `POST /api/patients/insurance` – Add/assign insurance to current user

Note: Many endpoints require a valid JWT access token.

## 🧩 Project Structure
```
src/main/java/com/hospital/hospitalManagementSystem/
  config/                 # App configs
  controllers/            # REST controllers
  dto/                    # Request/Response DTOs
  error/                  # Global exception handling
  models/                 # JPA entities
  repositories/           # Spring Data repositories
  security/               # JWT + OAuth2 + security config
  services/               # Business services
```

## ✅ Testing
Run tests:
```bash
./mvnw test
```
Sample tests live in:
- `src/test/java/com/hospital/hospitalManagementSystem/PatientTests.java`
- `src/test/java/com/hospital/hospitalManagementSystem/InsuranceTests.java`

## 🛠️ Useful Commands
```bash
# Clean & build
./mvnw clean package

# Run with profile (if you add profiles later)
./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
```

## 🚀 Deployment
- Package fat JAR:
```bash
./mvnw clean package
java -jar target/hospitalManagementSystem-0.0.1-SNAPSHOT.jar
```
- Provide environment via `application.yml` or environment variables
- Configure DB connectivity and OAuth credentials on the server/platform

## 🔒 Security & Secrets
- Real credentials must not be committed. This repo's `.gitignore` excludes `application*.yml|properties`.
- If secrets were accidentally committed earlier, remove from Git history and rotate.

## 🧾 License
This project is for learning/demo purposes. Add a license if you plan to distribute.

---

HMS – Helping healthcare run smoother. 🏥✨
