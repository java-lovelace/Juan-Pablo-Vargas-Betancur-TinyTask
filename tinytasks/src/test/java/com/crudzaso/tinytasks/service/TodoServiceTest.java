package com.crudzaso.tinytasks.service;

import com.crudzaso.tinytasks.exception.TodoNotFoundException;
import com.crudzaso.tinytasks.model.Todo;
import com.crudzaso.tinytasks.repository.TodoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

// Unit tests for the TodoService.
// Uses Mockito to mock the TodoRepository dependency.
@ExtendWith(MockitoExtension.class)
class TodoServiceTest {

    @Mock
    private TodoRepository todoRepository;

    @InjectMocks
    private TodoService todoService;

    @Test
    void testCreateTodo_Success() {
        // Positive case: Create valid todo
        String title = "Valid Title";
        Todo todoToSave = new Todo(null, title, false);
        Todo savedTodo = new Todo(1L, title, false);

        // When repository.save is called with any Todo object, return savedTodo
        when(todoRepository.save(any(Todo.class))).thenReturn(savedTodo);

        Todo result = todoService.createTodo(title);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals(title, result.getTitle());
        assertFalse(result.isDone());

        // Verify repository.save was called exactly once
        verify(todoRepository, times(1)).save(any(Todo.class));
    }

    @Test
    void testToggleTodoStatus_Success() {
        // Positive case: Toggle existing todo
        Todo existingTodo = new Todo(1L, "Test", false);

        when(todoRepository.findById(1L)).thenReturn(Optional.of(existingTodo));
        when(todoRepository.save(existingTodo)).thenReturn(existingTodo);

        Todo result = todoService.toggleTodoStatus(1L);

        assertTrue(result.isDone());
        verify(todoRepository, times(1)).findById(1L);
        verify(todoRepository, times(1)).save(existingTodo);
    }

    @Test
    void testToggleTodoStatus_NotFound() {
        // Negative case: Toggle non-existent todo
        when(todoRepository.findById(99L)).thenReturn(Optional.empty());

        // Assert that the specific exception is thrown
        assertThrows(TodoNotFoundException.class, () -> {
            todoService.toggleTodoStatus(99L);
        });

        // Verify save was never called
        verify(todoRepository, never()).save(any(Todo.class));
    }

    @Test
    void testDeleteTodo_Success() {
        // Positive case: Delete existing todo
        when(todoRepository.deleteById(1L)).thenReturn(true);

        // assertDoesNotThrow ensures no exception is thrown
        assertDoesNotThrow(() -> {
            todoService.deleteTodo(1L);
        });

        verify(todoRepository, times(1)).deleteById(1L);
    }

    @Test
    void testDeleteTodo_NotFound() {
        // Negative case: Delete non-existent todo
        when(todoRepository.deleteById(99L)).thenReturn(false);

        assertThrows(TodoNotFoundException.class, () -> {
            todoService.deleteTodo(99L);
        });

        verify(todoRepository, times(1)).deleteById(99L);
    }
}