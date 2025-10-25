package com.crudzaso.tinytasks.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.Map;

// Global exception handler to convert exceptions into standard HTTP error responses.
@ControllerAdvice
public class GlobalExceptionHandler {

    // Handles 404 Not Found errors.
    @ExceptionHandler(TodoNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleNotFoundException(TodoNotFoundException ex) {
        // Returns the required format: { "error": "Not found" }
        return new ResponseEntity<>(Map.of("error", "Not found"), HttpStatus.NOT_FOUND);
    }

    // Handles 400 Bad Request errors from our custom InvalidTodoException.
    @ExceptionHandler(InvalidTodoException.class)
    public ResponseEntity<Map<String, String>> handleInvalidTodoException(InvalidTodoException ex) {
        return new ResponseEntity<>(Map.of("error", ex.getMessage()), HttpStatus.BAD_REQUEST);
    }

    // Handles 400 Bad Request errors from @Valid validation failures.
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationException(MethodArgumentNotValidException ex) {
        // Get the first validation error message
        String defaultMessage = ex.getBindingResult().getAllErrors().get(0).getDefaultMessage();

        // Returns formats like: { "error": "Title is required" }
        return new ResponseEntity<>(Map.of("error", defaultMessage), HttpStatus.BAD_REQUEST);
    }
}