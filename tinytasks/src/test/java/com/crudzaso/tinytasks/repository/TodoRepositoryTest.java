package com.crudzaso.tinytasks.repository;

import com.crudzaso.tinytasks.model.Todo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

// Unit tests for the TodoRepository.
class TodoRepositoryTest {

    private TodoRepository repository;

    @BeforeEach
    void setUp() {
        // We test a fresh repository for each test
        repository = new TodoRepository();
    }

    @Test
    void testSaveAndFindById() {
        // Positive case: Save and retrieve
        Todo newTodo = new Todo(null, "Test task", false);
        Todo savedTodo = repository.save(newTodo);

        assertNotNull(savedTodo.getId());
        assertEquals("Test task", savedTodo.getTitle());

        Optional<Todo> found = repository.findById(savedTodo.getId());
        assertTrue(found.isPresent());
        assertEquals(savedTodo.getId(), found.get().getId());
    }

    @Test
    void testFindById_NotFound() {
        // Negative case: Find non-existent ID
        Optional<Todo> found = repository.findById(999L);
        assertFalse(found.isPresent());
    }

    @Test
    void testDeleteById() {
        // Positive case: Delete existing item
        Todo savedTodo = repository.save(new Todo(null, "To be deleted", false));
        Long id = savedTodo.getId();

        boolean wasDeleted = repository.deleteById(id);
        assertTrue(wasDeleted);

        Optional<Todo> found = repository.findById(id);
        assertFalse(found.isPresent());
    }

    @Test
    void testDeleteById_NotFound() {
        // Negative case: Delete non-existent item
        boolean wasDeleted = repository.deleteById(999L);
        assertFalse(wasDeleted);
    }

    @Test
    void testIdGeneration() {
        // Positive case: Ensure IDs are unique and incremental
        Todo todo1 = repository.save(new Todo(null, "Task 1", false));
        Todo todo2 = repository.save(new Todo(null, "Task 2", false));

        assertNotNull(todo1.getId());
        assertNotNull(todo2.getId());
        assertNotEquals(todo1.getId(), todo2.getId());
        assertTrue(todo2.getId() > todo1.getId());
    }
}