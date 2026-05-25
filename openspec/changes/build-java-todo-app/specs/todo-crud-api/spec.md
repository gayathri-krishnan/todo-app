## ADDED Requirements

### Requirement: Create a Todo
The system SHALL allow users to create a new Todo item by providing a title and an optional description. The system SHALL assign a unique ID, set `completed` to false, and record a `createdAt` timestamp.

#### Scenario: Successful creation with title only
- **WHEN** a POST request is sent to `/api/todos` with a JSON body containing a non-blank `title`
- **THEN** the system returns HTTP 201 with the created Todo including `id`, `title`, `description` (null), `completed` (false), and `createdAt`

#### Scenario: Successful creation with title and description
- **WHEN** a POST request is sent to `/api/todos` with a JSON body containing a non-blank `title` and a `description`
- **THEN** the system returns HTTP 201 with the created Todo including the provided `title` and `description`

#### Scenario: Missing title
- **WHEN** a POST request is sent to `/api/todos` with a blank or missing `title`
- **THEN** the system returns HTTP 400 with a validation error message

### Requirement: List all Todos
The system SHALL return all existing Todo items when requested.

#### Scenario: Retrieve all todos
- **WHEN** a GET request is sent to `/api/todos`
- **THEN** the system returns HTTP 200 with a JSON array of all Todo items

#### Scenario: Empty list
- **WHEN** a GET request is sent to `/api/todos` and no todos exist
- **THEN** the system returns HTTP 200 with an empty JSON array

### Requirement: Get a single Todo by ID
The system SHALL return a single Todo item by its ID.

#### Scenario: Todo exists
- **WHEN** a GET request is sent to `/api/todos/{id}` with an existing ID
- **THEN** the system returns HTTP 200 with the Todo item

#### Scenario: Todo not found
- **WHEN** a GET request is sent to `/api/todos/{id}` with a non-existent ID
- **THEN** the system returns HTTP 404 with an error message

### Requirement: Update a Todo
The system SHALL allow updating a Todo's title, description, and completed status.

#### Scenario: Successful full update
- **WHEN** a PUT request is sent to `/api/todos/{id}` with a valid JSON body containing `title`, `description`, and `completed`
- **THEN** the system returns HTTP 200 with the updated Todo item

#### Scenario: Update non-existent todo
- **WHEN** a PUT request is sent to `/api/todos/{id}` with a non-existent ID
- **THEN** the system returns HTTP 404 with an error message

#### Scenario: Update with invalid data
- **WHEN** a PUT request is sent to `/api/todos/{id}` with a blank `title`
- **THEN** the system returns HTTP 400 with a validation error message

### Requirement: Delete a Todo
The system SHALL allow deleting a Todo item by its ID.

#### Scenario: Successful deletion
- **WHEN** a DELETE request is sent to `/api/todos/{id}` with an existing ID
- **THEN** the system returns HTTP 204 with no body

#### Scenario: Delete non-existent todo
- **WHEN** a DELETE request is sent to `/api/todos/{id}` with a non-existent ID
- **THEN** the system returns HTTP 404 with an error message

### Requirement: Consistent error responses
The system SHALL return all error responses in a consistent JSON format containing `status`, `message`, and `timestamp` fields.

#### Scenario: Validation error format
- **WHEN** any request fails validation
- **THEN** the error response contains `status` (integer), `message` (string with field-level detail), and `timestamp` (ISO-8601 string)

#### Scenario: Not found error format
- **WHEN** a requested resource does not exist
- **THEN** the error response contains `status` (404), `message` describing the missing resource, and `timestamp` (ISO-8601 string)
