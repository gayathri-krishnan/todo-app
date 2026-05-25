## Context

The project is a greenfield Spring Boot 4 application (Java 21, Maven) containing only the bootstrap class. The pom.xml already includes `spring-boot-starter-webmvc` and `spring-boot-starter-validation` with corresponding test starters. No application logic, no database, no existing API surface.

## Goals / Non-Goals

**Goals:**
- Provide a complete CRUD REST API for Todo items at `/api/todos`
- Serve a web UI for managing Todos from static resources
- Use clean layered architecture: controller → service → repository
- Validate all requests with Jakarta Bean Validation
- Return consistent, structured error responses for all failure cases

**Non-Goals:**
- Database persistence (explicitly deferred to a separate change)
- Authentication or authorization
- Pagination, sorting, or filtering
- Deployment, containerization, or CI/CD setup

## Decisions

### 1. Layered package structure

Organize code into `com.example.todo.{controller,service,repository,model,dto,exception}`. This enforces separation of concerns and aligns with Spring Boot conventions.

**Alternative**: Flat single package — rejected; does not scale and makes dependency direction unclear.

### 2. In-memory storage with ConcurrentHashMap

Implement `TodoRepository` as a Spring `@Repository` bean backed by `ConcurrentHashMap<Long, Todo>` with `AtomicLong` for ID generation. Provides thread-safe concurrent access without external dependencies.

**Alternative**: H2 embedded database — rejected; project constraints explicitly prohibit databases until a separate persistence change is approved.

### 3. Separate DTOs for API boundary

Use `CreateTodoRequest`, `UpdateTodoRequest`, and `TodoResponse` to decouple the REST contract from the internal `Todo` model. Validation annotations live on request DTOs only.

**Alternative**: Expose model directly — rejected; couples internal changes to API evolution and mixes persistence concerns with validation.

### 4. Global exception handling via @RestControllerAdvice

A single `GlobalExceptionHandler` class handles `TodoNotFoundException` (404), `MethodArgumentNotValidException` (400), and any unexpected errors. All responses use a consistent `ErrorResponse` DTO with `status`, `message`, and `timestamp`.

### 5. Static frontend served by Spring Boot

Place HTML/CSS/JS in `src/main/resources/static/`. Spring Boot auto-serves these at the root. The UI uses vanilla JavaScript with the Fetch API to call the REST endpoints — no build tooling or framework dependencies needed.

**Alternative**: Thymeleaf server-side rendering — rejected; static SPA is simpler, decouples frontend from backend, and allows independent iteration.

## Risks / Trade-offs

- [Data loss on restart] → Acceptable for v1; in-memory is explicitly scoped. Future persistence change will address.
- [No concurrent user isolation] → Single shared store is fine for a learning/demo application.
- [No pagination] → List endpoint returns all todos. Acceptable at small scale; can be added later as a non-breaking enhancement.
- [No build tooling for frontend] → Vanilla JS keeps things simple but limits scalability. Acceptable for a todo app.
