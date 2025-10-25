package com.crudzaso.tinytasks.controller;

import com.crudzaso.tinytasks.dto.CreateTodoRequest;
import com.crudzaso.tinytasks.model.Todo;
import com.crudzaso.tinytasks.service.TodoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// REST Controller for managing Todo items.
// Handles all HTTP requests for /api/todos.
@RestController
@RequestMapping("/api/todos")
public class TodoController {

    private final TodoService todoService;

    public TodoController(TodoService todoService) {
        this.todoService = todoService;
    }

    // GET /api/todos
    // Retrieves all todo items.
    @GetMapping
    public List<Todo> getAllTodos() {
        return todoService.getAllTodos();
    }

    // POST /api/todos
    // Creates a new todo item.
    // @Valid triggers validation on the request body.
    @PostMapping
    public ResponseEntity<Todo> createTodo(@Valid @RequestBody CreateTodoRequest request) {
        Todo createdTodo = todoService.createTodo(request.getTitle());
        // Return 201 Created status
        return new ResponseEntity<>(createdTodo, HttpStatus.CREATED);
    }

    // PUT /api/todos/{id}/toggle
    // Toggles the 'done' status of a specific todo.
    @PutMapping("/{id}/toggle")
    public Todo toggleTodo(@PathVariable Long id) {
        return todoService.toggleTodoStatus(id);
    }

    // DELETE /api/todos/{id}
    // Deletes a specific todo.
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT) // Return 204 No Content on success
    public void deleteTodo(@PathVariable Long id) {
        todoService.deleteTodo(id);
    }
}