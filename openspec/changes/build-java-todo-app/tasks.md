## 1. Model and Repository

- [x] 1.1 Create `Todo` model class with fields: id (Long), title (String), description (String), completed (boolean), createdAt (LocalDateTime)
- [x] 1.2 Create `TodoRepository` class annotated with @Repository, backed by ConcurrentHashMap and AtomicLong ID generator
- [x] 1.3 Implement repository methods: save, findAll, findById, deleteById, existsById

## 2. DTOs and Validation

- [x] 2.1 Create `CreateTodoRequest` DTO with @NotBlank title and optional description
- [x] 2.2 Create `UpdateTodoRequest` DTO with @NotBlank title, optional description, and completed (boolean) field
- [x] 2.3 Create `TodoResponse` DTO with id, title, description, completed, and createdAt fields
- [x] 2.4 Create `ErrorResponse` DTO with status (int), message (String), and timestamp (LocalDateTime) fields

## 3. Exception Handling

- [x] 3.1 Create `TodoNotFoundException` runtime exception class
- [x] 3.2 Create `GlobalExceptionHandler` with @RestControllerAdvice
- [x] 3.3 Handle MethodArgumentNotValidException returning 400 with field-level error messages
- [x] 3.4 Handle TodoNotFoundException returning 404 with consistent error format

## 4. Service Layer

- [x] 4.1 Create `TodoService` class with constructor-injected TodoRepository
- [x] 4.2 Implement createTodo: map CreateTodoRequest to Todo, set defaults (completed=false, createdAt=now), save, return TodoResponse
- [x] 4.3 Implement getAllTodos: return list of TodoResponse
- [x] 4.4 Implement getTodoById: find or throw TodoNotFoundException, return TodoResponse
- [x] 4.5 Implement updateTodo: find or throw, apply updates, save, return TodoResponse
- [x] 4.6 Implement deleteTodo: verify exists or throw, then delete

## 5. Controller

- [x] 5.1 Create `TodoController` with @RestController, @RequestMapping("/api/todos"), and constructor-injected TodoService
- [x] 5.2 Implement POST / endpoint: @Valid request body, returns 201 Created with TodoResponse
- [x] 5.3 Implement GET / endpoint: returns 200 with list of TodoResponse
- [x] 5.4 Implement GET /{id} endpoint: returns 200 with TodoResponse
- [x] 5.5 Implement PUT /{id} endpoint: @Valid request body, returns 200 with updated TodoResponse
- [x] 5.6 Implement DELETE /{id} endpoint: returns 204 No Content

## 6. Web UI

- [x] 6.1 Create `src/main/resources/static/index.html` with todo app layout (input field, add button, todo list container)
- [x] 6.2 Add CSS styling for the todo list, form, and completion states
- [x] 6.3 Implement JavaScript: fetch and render all todos on page load
- [x] 6.4 Implement JavaScript: add-todo form submission via POST fetch
- [x] 6.5 Implement JavaScript: toggle completion via PUT fetch on checkbox click
- [x] 6.6 Implement JavaScript: delete todo via DELETE fetch on delete button click

## 7. Tests

- [x] 7.1 Write unit tests for TodoService covering all CRUD operations and error cases
- [x] 7.2 Write integration tests for TodoController using MockMvc covering all endpoints
- [x] 7.3 Verify validation error scenarios return proper 400 responses with field messages
