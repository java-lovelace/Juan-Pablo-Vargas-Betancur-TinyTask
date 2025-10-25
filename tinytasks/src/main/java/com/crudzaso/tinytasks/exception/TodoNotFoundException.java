package com.crudzaso.tinytasks.exception;

// Exception thrown when a Todo item is not found (HTTP 404).
public class TodoNotFoundException extends RuntimeException {
    public TodoNotFoundException(String message) {
        super(message);
    }
}