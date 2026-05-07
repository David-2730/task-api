package com.example.taskapi.exception;

// This exception is thrown when a task is not found in the database.
// Spring will catch it and return a 404 response.
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }
}
