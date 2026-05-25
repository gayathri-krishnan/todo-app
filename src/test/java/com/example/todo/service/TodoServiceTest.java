package com.example.todo.service;

import com.example.todo.dto.CreateTodoRequest;
import com.example.todo.dto.TodoResponse;
import com.example.todo.dto.UpdateTodoRequest;
import com.example.todo.exception.TodoNotFoundException;
import com.example.todo.repository.TodoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TodoServiceTest {

    private TodoService todoService;
    private TodoRepository todoRepository;

    @BeforeEach
    void setUp() {
        todoRepository = new TodoRepository();
        todoService = new TodoService(todoRepository);
    }

    @Test
    void createTodo_withValidRequest_returnsTodoResponse() {
        CreateTodoRequest request = new CreateTodoRequest();
        request.setTitle("Test todo");
        request.setDescription("Test description");

        TodoResponse response = todoService.createTodo(request);

        assertNotNull(response.getId());
        assertEquals("Test todo", response.getTitle());
        assertEquals("Test description", response.getDescription());
        assertFalse(response.isCompleted());
        assertNotNull(response.getCreatedAt());
    }

    @Test
    void createTodo_withoutDescription_returnsNullDescription() {
        CreateTodoRequest request = new CreateTodoRequest();
        request.setTitle("Title only");

        TodoResponse response = todoService.createTodo(request);

        assertEquals("Title only", response.getTitle());
        assertNull(response.getDescription());
    }

    @Test
    void getAllTodos_whenEmpty_returnsEmptyList() {
        List<TodoResponse> todos = todoService.getAllTodos();

        assertTrue(todos.isEmpty());
    }

    @Test
    void getAllTodos_withTodos_returnsAllTodos() {
        CreateTodoRequest request1 = new CreateTodoRequest();
        request1.setTitle("First");
        CreateTodoRequest request2 = new CreateTodoRequest();
        request2.setTitle("Second");

        todoService.createTodo(request1);
        todoService.createTodo(request2);

        List<TodoResponse> todos = todoService.getAllTodos();

        assertEquals(2, todos.size());
    }

    @Test
    void getTodoById_withExistingId_returnsTodo() {
        CreateTodoRequest request = new CreateTodoRequest();
        request.setTitle("Find me");
        TodoResponse created = todoService.createTodo(request);

        TodoResponse found = todoService.getTodoById(created.getId());

        assertEquals(created.getId(), found.getId());
        assertEquals("Find me", found.getTitle());
    }

    @Test
    void getTodoById_withNonExistentId_throwsNotFoundException() {
        assertThrows(TodoNotFoundException.class, () -> todoService.getTodoById(999L));
    }

    @Test
    void updateTodo_withExistingId_updatesAndReturnsTodo() {
        CreateTodoRequest createRequest = new CreateTodoRequest();
        createRequest.setTitle("Original");
        TodoResponse created = todoService.createTodo(createRequest);

        UpdateTodoRequest updateRequest = new UpdateTodoRequest();
        updateRequest.setTitle("Updated");
        updateRequest.setDescription("New description");
        updateRequest.setCompleted(true);

        TodoResponse updated = todoService.updateTodo(created.getId(), updateRequest);

        assertEquals("Updated", updated.getTitle());
        assertEquals("New description", updated.getDescription());
        assertTrue(updated.isCompleted());
    }

    @Test
    void updateTodo_withNonExistentId_throwsNotFoundException() {
        UpdateTodoRequest request = new UpdateTodoRequest();
        request.setTitle("Whatever");

        assertThrows(TodoNotFoundException.class, () -> todoService.updateTodo(999L, request));
    }

    @Test
    void deleteTodo_withExistingId_removesTodo() {
        CreateTodoRequest request = new CreateTodoRequest();
        request.setTitle("Delete me");
        TodoResponse created = todoService.createTodo(request);

        todoService.deleteTodo(created.getId());

        assertThrows(TodoNotFoundException.class, () -> todoService.getTodoById(created.getId()));
    }

    @Test
    void deleteTodo_withNonExistentId_throwsNotFoundException() {
        assertThrows(TodoNotFoundException.class, () -> todoService.deleteTodo(999L));
    }
}
