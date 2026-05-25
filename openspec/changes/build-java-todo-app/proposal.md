## Why

The project currently contains only the Spring Boot bootstrap class with no application logic. We need the core Todo management functionality — a REST API and a web frontend — so users can create, view, update, and delete Todos. In-memory storage keeps the first version simple and free of database dependencies.

## What Changes

- Add a REST API with full CRUD operations for Todo items
- Add request validation using Jakarta Bean Validation
- Add in-memory storage backed by ConcurrentHashMap
- Add consistent error handling with structured error responses
- Add a web-based frontend for creating and managing Todos

## Capabilities

### New Capabilities
- `todo-crud-api`: REST endpoints for creating, listing, getting, updating, and deleting Todo items with validation and error handling
- `todo-ui`: Web-based UI for managing Todos (add, view, toggle completion, delete)

### Modified Capabilities

## Impact

- New packages under `com.example.todo`: controller, service, model, dto, exception
- New REST API surface at `/api/todos`
- New static web assets in `src/main/resources/static/`
- No new external dependencies beyond what is already in pom.xml
