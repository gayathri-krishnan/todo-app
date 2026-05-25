## ADDED Requirements

### Requirement: Display todo list
The UI SHALL display all existing Todo items in a list format showing each item's title and completion status.

#### Scenario: Page load with existing todos
- **WHEN** the user navigates to the application root URL
- **THEN** the UI fetches all todos from `/api/todos` and displays them in a list with titles and completion indicators

#### Scenario: Page load with no todos
- **WHEN** the user navigates to the application root URL and no todos exist
- **THEN** the UI displays an empty state message indicating no todos are present

### Requirement: Add a new todo
The UI SHALL provide an input field and a submit mechanism to create new Todo items.

#### Scenario: Successful creation via form
- **WHEN** the user types a title in the input field and submits (click button or press Enter)
- **THEN** the UI sends a POST request to `/api/todos` and adds the new todo to the displayed list without a full page reload

#### Scenario: Empty input rejected
- **WHEN** the user attempts to submit with an empty input field
- **THEN** the UI prevents submission and indicates the title is required

### Requirement: Toggle todo completion
The UI SHALL allow users to mark a Todo as completed or not completed.

#### Scenario: Mark as completed
- **WHEN** the user clicks the completion toggle on an incomplete todo
- **THEN** the UI sends a PUT request updating `completed` to true and visually indicates completion (e.g., strikethrough text)

#### Scenario: Mark as not completed
- **WHEN** the user clicks the completion toggle on a completed todo
- **THEN** the UI sends a PUT request updating `completed` to false and removes the completion visual indicator

### Requirement: Delete a todo
The UI SHALL provide a mechanism to delete each Todo item.

#### Scenario: Successful deletion
- **WHEN** the user clicks the delete control on a todo item
- **THEN** the UI sends a DELETE request to `/api/todos/{id}` and removes the item from the displayed list without a full page reload
