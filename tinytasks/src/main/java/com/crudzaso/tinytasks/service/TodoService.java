package com.crudzaso.tinytasks.service;

import com.crudzaso.tinytasks.exception.InvalidTodoException;
import com.crudzaso.tinytasks.exception.TodoNotFoundException;
import com.crudzaso.tinytasks.model.Todo;
import com.crudzaso.tinytasks.repository.TodoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

// Service layer for business logic related to Todo items.
@Service
public class TodoService {

    private final TodoRepository todoRepository;

    // Dependency injection via constructor
    public TodoService(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    // Retrieves all Todo items.
    public List<Todo> getAllTodos() {
        return todoRepository.findAll();
    }

    // Creates a new Todo item.
    public Todo createTodo(String title) {
        // The controller layer (with @Valid) already checked for min length.
        // We could add more business-specific checks here if needed.

        Todo newTodo = new Todo();
        newTodo.setTitle(title);
        newTodo.setDone(false); // New tasks are always not done

        return todoRepository.save(newTodo);
    }

    // Toggles the 'done' status of a Todo item.
    public Todo toggleTodoStatus(Long id) {
        // Find the todo or throw 404
        Todo existingTodo = todoRepository.findById(id)
                .orElseThrow(() -> new TodoNotFoundException("Todo not found with id: " + id));

        // Apply business logic (toggle status)
        existingTodo.setDone(!existingTodo.isDone());

        // Save the change
        return todoRepository.save(existingTodo);
    }

    // Deletes a Todo item.
    public void deleteTodo(Long id) {
        boolean wasDeleted = todoRepository.deleteById(id);
        if (!wasDeleted) {
            // If deleteById returned false, it means no item was found
            throw new TodoNotFoundException("Todo not found with id: " + id);
        }
    }
}