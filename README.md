
# 🔐 Authentication & Authorization API – Spring Boot

A secure **Authentication and Authorization REST API** built using **Spring Boot**, **Spring Security**, **JWT**, and **H2/MySQL**.  
This project demonstrates real-world authentication flows including **user registration, login, role-based access control**, and **JWT-based security**.

---

## 🚀 Features

- User Registration & Login
- JWT-based Authentication
- Role-based Authorization (ADMIN / USER)
- Secure Password Encryption (BCrypt)
- Global Exception Handling
- Integration Testing (MockMvc)
- Docker & Docker Compose support
- H2 Database (for testing)
- H2 Console UI

---

## 🛠 Tech Stack

- **Java  21**
- **Spring Boot**
- **Spring Security**
- **JWT (JSON Web Token)**
- **Spring Data JPA**
- **H2 Database**
- **Maven**
- **Docker & Docker Compose**
- **JUnit 5 / MockMvc**
- 
##  📁 Project Structure

```
src
├── main
│   ├── java
│   │   └── com.techpluse
│   │       ├── aspect
│   │       ├── config
│   │       ├── controller
│   │       ├── dto
│   │       ├── endpoint
│   │       ├── entities
│   │       ├── exceptions
│   │       ├── helpers
│   │       ├── repository
│   │       ├── security
│   │       ├── service
│   │       ├── util
│   └── resources
│       ├── application.yml
│       ├── application-dev.yml
│       ├── application-test.yml
│       └── logback.xml
└── test
    └── java
        └── controllerTest

```

### 📦 Package Overview
- **controller** – REST API endpoints
- **service** – Business logic
- **repository** – Database access
- **security** – JWT & Spring Security
- **config** – App & security configurations
- **aspect** – AOP (logging, monitoring)
- **endpoint** – API contracts
- **helpers/util** – Utility classes

---

## 🔑 Authentication Flow

1. User registers using `/auth/register`
2. Password is encrypted using **BCrypt**
3. User logs in using `/auth/login`
4. Server generates a **JWT token**
5. Client sends JWT token in `Authorization` header
6. Role-based access is enforced using `@PreAuthorize`

---

## 📌 API Endpoints

### 🔐 Auth APIs

| Method | Endpoint | Description |
|------|--------|------------|
| POST | `/api/v1/auth/register` | Register new user |
| POST | `/api/v1/auth/login` | Login and get JWT |

---

### 👤 User APIs

| Method | Endpoint | Role |
|------|--------|------|
| GET | `/api/v1/user/{id}` | USER |
| GET | `/api/v1/user/email/{email}` | USER |
| PUT | `/api/v1/user/{id}` | USER |
| DELETE | `/api/v1/user/{id}` | USER |

---

### 🛡 Admin APIs

| Method | Endpoint | Role |
|------|--------|------|
| POST | `/api/v1/admin/create-admin` | ADMIN |
| POST | `/api/v1/admin/assign-admin/{userId}` | ADMIN |

---

## 🧪 Testing

- Integration testing using **MockMvc**
- Controller-level API tests
- Exception handling tests
- Security flow tested (401 / 403 / 409 cases)

Run tests:
```bash
  mvn test
``` 
-----
## 📊 Code Coverage

Controller-level integration tests

Coverage verified using IntelliJ Coverage Tool

Target coverage: 80%+

----
## 🐳 Docker Setup

- Build JAR
- mvn clean package -DskipTests

- Run with Docker Compose
- docker-compose up -d --build

- Stop containers
- docker-compose down
---

 ## 🗄 H2 Database

- H2 is used for testing

- H2 Console enabled

- Access H2 Console
http://localhost:8080/h2-console


- JDBC URL
- jdbc:h2:file:/data/testdb
----

## 🧠 Exception Handling

- Centralized exception handling using @RestControllerAdvice:

- 400 – Bad Request

- 401 – Unauthorized

- 403 – Forbidden

- 404 – Resource Not Found

- 409 – Conflict

- 500 – Internal Server Error

--- 

## 🧑‍💻 Author

**Abhishek Narkhede**  
🚀 Java Backend Developer

**Tech Stack:** Spring Boot • Spring Security • JWT • Docker  
