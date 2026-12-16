# to-doApp

![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.0.5-brightgreen)
![H2](https://img.shields.io/badge/Database-H2-blue)
![Tests](https://img.shields.io/badge/tests-5%20passing-brightgreen)

A task manager (to-do list) REST API built with **Spring Boot**, **Spring Data JPA** and an in-memory **H2** database. The project is a practice ground for a clean, layered backend architecture.

> **Status:** CRUD API working, with validation, JSON error responses and integration tests.

## Tech stack

- Java 21
- Spring Boot 4 (Spring Web MVC)
- Spring Data JPA
- Bean Validation (Jakarta)
- H2 in-memory database and H2 console
- Spring Boot DevTools
- Maven Wrapper
- JUnit 5

## Architecture

```text
com.todoapp.demo
├── controller   # REST controllers (HTTP layer)
├── service      # Business logic
├── repository   # Spring Data JPA repositories
├── model        # JPA entities (Task)
├── dto          # Request and response objects
└── exception    # TaskNotFoundException and global error handler
```

## Endpoints

| Method | Path | Description |
| --- | --- | --- |
| `GET` | `/api/tasks` | List tasks, newest first. Optional filter: `?completed=true\|false` |
| `GET` | `/api/tasks/{id}` | Get one task |
| `POST` | `/api/tasks` | Create a task |
| `PUT` | `/api/tasks/{id}` | Update a task |
| `PATCH` | `/api/tasks/{id}/complete` | Mark a task as completed |
| `DELETE` | `/api/tasks/{id}` | Delete a task |

### Task JSON

```json
{
  "id": 1,
  "title": "Study Spring",
  "description": "JPA and validation",
  "completed": false,
  "createdAt": "2026-12-16T05:50:00"
}
```

`title` is required (max. 120 characters); `description` is optional (max. 500). Errors are returned as [Problem Details](https://www.rfc-editor.org/rfc/rfc9457) JSON, for example a `400` when the title is blank or a `404` when the task does not exist.

## Requirements

- Java 21 or newer
- Maven is optional: the repository includes the Maven Wrapper (`mvnw`)

## Run locally

```bash
./mvnw spring-boot:run        # Linux / macOS
mvnw.cmd spring-boot:run      # Windows
```

The application starts on <http://localhost:8080>. Data lives in memory and is reset on every restart.

### Try it with curl

```bash
# Create
curl -X POST http://localhost:8080/api/tasks \
     -H "Content-Type: application/json" \
     -d '{"title":"Study Spring","description":"JPA and validation"}'

# List / filter
curl http://localhost:8080/api/tasks
curl "http://localhost:8080/api/tasks?completed=false"

# Mark as completed, then delete
curl -X PATCH http://localhost:8080/api/tasks/1/complete
curl -X DELETE http://localhost:8080/api/tasks/1
```

The H2 console is available at <http://localhost:8080/h2-console> (JDBC URL `jdbc:h2:mem:todos`, user `sa`, empty password).

## Run the tests

```bash
./mvnw test
```

`TaskControllerTests` covers create, read, update, complete, filter, delete, validation errors and 404s through `MockMvc`.

## Roadmap

- [x] Project setup with Spring Web, Spring Data JPA, H2 and DevTools
- [x] `Task` entity and repository
- [x] Service layer with validation
- [x] REST controller with CRUD endpoints
- [x] Global exception handling
- [x] Integration tests
- [ ] Persistent database (PostgreSQL) with profiles
- [ ] Simple web front end

## Author

Developed by [DQVA05](https://github.com/DQVA05).
