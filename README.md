# to-doApp

![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.0.5-brightgreen)
![H2](https://img.shields.io/badge/Database-H2-blue)
![Status](https://img.shields.io/badge/status-in%20progress-yellow)

A task manager (to-do list) REST API built with **Spring Boot**, **Spring Data JPA** and an in-memory **H2** database. The project is a practice ground for a clean, layered backend architecture.

> **Status:** project scaffolding is ready (dependencies, build and a context test). The domain, endpoints and layers below are the next steps.

## Tech stack

- Java 21
- Spring Boot 4 (Spring Web MVC)
- Spring Data JPA
- H2 in-memory database and H2 console
- Spring Boot DevTools
- Maven Wrapper
- JUnit 5

## Planned architecture

```text
com.todoapp.demo
├── controller   # REST controllers (HTTP layer)
├── service      # Business logic
├── repository   # Spring Data JPA repositories
├── model        # JPA entities (Task)
├── dto          # Request and response objects
├── exception    # Custom exceptions and global error handler
└── config       # Application configuration
```

## Planned endpoints

| Method | Path | Description |
| --- | --- | --- |
| `GET` | `/api/tasks` | List all tasks |
| `GET` | `/api/tasks/{id}` | Get one task |
| `POST` | `/api/tasks` | Create a task |
| `PUT` | `/api/tasks/{id}` | Update a task |
| `PATCH` | `/api/tasks/{id}/complete` | Mark a task as completed |
| `DELETE` | `/api/tasks/{id}` | Delete a task |

## Requirements

- Java 21 or newer
- Maven is optional: the repository includes the Maven Wrapper (`mvnw`)

## Run locally

```bash
./mvnw spring-boot:run        # Linux / macOS
mvnw.cmd spring-boot:run      # Windows
```

The application starts on <http://localhost:8080>.

## Run the tests

```bash
./mvnw test
```

## Roadmap

- [x] Project setup with Spring Web, Spring Data JPA, H2 and DevTools
- [ ] `Task` entity and repository
- [ ] Service layer with validation
- [ ] REST controller with CRUD endpoints
- [ ] Global exception handling
- [ ] Unit and integration tests

## Author

Developed by [DQVA05](https://github.com/DQVA05).
