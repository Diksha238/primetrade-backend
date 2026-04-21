# Primetrade.ai – Task Manager API

A secure, scalable REST API built with **Spring Boot 3**, featuring JWT authentication, Role-Based Access Control (RBAC), and full CRUD for task management.

## Live Repositories
- Backend: https://github.com/Diksha238/primetrade-backend
- Frontend: https://github.com/Diksha238/primetrade-ui

---

## Tech Stack

| Layer        | Technology                        |
|--------------|-----------------------------------|
| Framework    | Spring Boot 3.2                   |
| Security     | Spring Security + JWT (jjwt)      |
| Database     | PostgreSQL + Spring Data JPA      |
| Docs         | Springdoc OpenAPI (Swagger UI)    |
| Build Tool   | Maven                             |
| Frontend     | React.js (Vite)                   |

---

## Prerequisites

- Java 17+
- Maven 3.8+
- PostgreSQL 14+
- Node.js 18+ (for frontend)

---

## Backend Setup

### 1. Create PostgreSQL Database

```sql
CREATE DATABASE primetrade_db;
```

### 2. Configure `application.properties`

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/primetrade_db
spring.datasource.username=YOUR_DB_USER
spring.datasource.password=YOUR_DB_PASSWORD
app.jwt.secret=your_256bit_secret_key_here
```

### 3. Run the Backend

```bash
cd primetrade-backend
mvn clean install
mvn spring-boot:run
```

Backend runs at: `http://localhost:8080`

---

## API Documentation

Swagger UI: `http://localhost:8080/swagger-ui.html`

Raw OpenAPI JSON: `http://localhost:8080/api-docs`

---

## API Endpoints

### Auth (Public)
| Method | Endpoint                  | Description         |
|--------|---------------------------|---------------------|
| POST   | `/api/v1/auth/register`   | Register new user   |
| POST   | `/api/v1/auth/login`      | Login, get JWT      |

### Tasks (JWT Required)
| Method | Endpoint              | Description                        |
|--------|-----------------------|------------------------------------|
| GET    | `/api/v1/tasks`       | Get tasks (admin=all, user=own)    |
| GET    | `/api/v1/tasks/{id}`  | Get task by ID                     |
| POST   | `/api/v1/tasks`       | Create task                        |
| PUT    | `/api/v1/tasks/{id}`  | Update task                        |
| DELETE | `/api/v1/tasks/{id}`  | Delete task                        |

### Usage
Add JWT to all protected requests:
```
Authorization: Bearer <your_token>
```

---

## Roles

| Role  | Permissions                                   |
|-------|-----------------------------------------------|
| USER  | CRUD on own tasks only                        |
| ADMIN | CRUD on all tasks + see all users' tasks      |

To create an ADMIN, set `"role": "ADMIN"` in the register request body.

---

## Frontend Setup

```bash
cd primetrade-frontend
npm install
npm run dev
```

Frontend runs at: `http://localhost:3000`

---

## Security Practices

- Passwords hashed with **BCrypt** (strength 10)
- JWT tokens are **stateless** — no server-side session
- Input validation via **Bean Validation** (`@Valid`)
- **CORS** restricted to `localhost:3000` in dev
- Global exception handler prevents stack trace leakage

---

## Scalability Note

This project is designed for horizontal scalability:

- **Stateless JWT** allows any instance to validate tokens without shared session storage — scale backend horizontally behind a load balancer (NGINX / AWS ALB) with zero changes.
- **API versioning** (`/api/v1/`) ensures backward compatibility when introducing breaking changes.
- **Modular package structure** (`auth/`, `task/`, `user/`, `config/`, `exception/`) maps cleanly to microservices — each package can be extracted into its own Spring Boot service with its own DB.
- **Redis caching** can be layered onto `TaskService.getAllTasks()` with `@Cacheable` to reduce DB load under high read traffic.
- **Docker-ready** — add a `Dockerfile` + `docker-compose.yml` to containerize the app and PostgreSQL together for consistent deployments.
- **Database connection pooling** via HikariCP (Spring Boot default) handles concurrent requests efficiently.

---

## Project Structure

```
primetrade-backend/
├── src/main/java/com/primetrade/app/
│   ├── auth/           # Register, Login, JWT auth
│   ├── task/           # Task entity, CRUD, service
│   ├── user/           # User entity, repo, Role enum
│   ├── config/         # SecurityConfig, JwtService, JwtAuthFilter, Swagger
│   └── exception/      # GlobalExceptionHandler, custom exceptions
└── src/main/resources/
    └── application.properties
```
