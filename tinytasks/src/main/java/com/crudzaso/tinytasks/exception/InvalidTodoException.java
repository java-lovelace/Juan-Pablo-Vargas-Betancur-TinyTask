package com.crudzaso.tinytasks.exception;

// Exception thrown for invalid Todo data (HTTP 400).
public class InvalidTodoException extends RuntimeException {
    public InvalidTodoException(String message) {
        super(message);
    }
}