# Task Manager REST API

A secured REST API for task management built with Spring Boot, Spring Security, Hibernate/JPA, and MySQL.

## Features

- CRUD operations for tasks
- RESTful API design
- Spring Security authentication and authorization
- JDBC authentication with MySQL
- Global exception handling
- Request validation
- Layered architecture (Controller → Service → Repository)

## Pre-requisites

- Java 21
- MySQL
- Maven

## Tech Stack

- Java
- Spring Boot
- Spring Security
- Spring Data JPA / Hibernate
- MySQL
- Maven

## Database Setup

This project uses MySQL.

### 1. Create Database

Create the database using the script:
```text
database/create-db.sql
```

### 2. Create Local Configuration File

Create the following file:
```text
src/main/resources/application-local.properties
```

Add your local database credentials:
```properties
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD
```

### 3. Configure Spring Profile
The application uses the `local` Spring profile for local development.

## Security

Role-based authorization:

| Role | Permissions |
|------|-------------|
| USER | Read tasks |
| ADMIN | Full CRUD access |

## Security Setup

Spring Security uses JDBC authentication.

Create and populate the `users` and `authorities` tables using the script:
```text
database/setup-users-basic-auth.sql
```

## API Endpoints

| Method | Endpoint | Access |
|---|---|---|
| GET | `/api/tasks` | USER, ADMIN |
| GET | `/api/tasks/{id}` | USER, ADMIN |
| POST | `/api/tasks` | ADMIN |
| PUT | `/api/tasks/{id}` | ADMIN |
| DELETE | `/api/tasks/{id}` | ADMIN |

## Running the Application

1. Clone repository

```bash
git clone <repo-url>
```

2. Run application

```bash
.\mvnw spring-boot:run
```

## Future Improvements

- JWT authentication
- Swagger/OpenAPI documentation
- Docker support
- DTO layer
- Pagination