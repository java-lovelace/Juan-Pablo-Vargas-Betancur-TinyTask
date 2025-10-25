package com.crudzaso.tinytasks.repository;

import com.crudzaso.tinytasks.model.Todo;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

// In-memory repository for managing Todo items.
// Uses a ConcurrentHashMap for thread-safe storage.
@Repository
public class TodoRepository {

    // Thread-safe map for storing todos
    private final Map<Long, Todo> todoStore = new ConcurrentHashMap<>();

    // Thread-safe counter for generating unique IDs
    private final AtomicLong idCounter = new AtomicLong();

    // Finds all Todo items.
    public List<Todo> findAll() {
        // Return an immutable copy
        return new ArrayList<>(todoStore.values());
    }

    // Finds a Todo item by its ID.
    public Optional<Todo> findById(Long id) {
        return Optional.ofNullable(todoStore.get(id));
    }

    // Saves a new or updates an existing Todo item.
    // If todo.id is null, it's a new item and a new ID is generated.
    public Todo save(Todo todo) {
        if (todo.getId() == null) {
            // This is a new todo, generate an ID
            long newId = idCounter.incrementAndGet();
            todo.setId(newId);
        }
        todoStore.put(todo.getId(), todo);
        return todo;
    }

    // Deletes a Todo item by its ID.
    public boolean deleteById(Long id) {
        // remove() returns the value associated with the key,
        // or null if no mapping existed.
        return todoStore.remove(id) != null;
    }
}