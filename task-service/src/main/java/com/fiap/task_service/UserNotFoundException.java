package com.fiap.task_service;

public class UserNotFoundException extends RuntimeException {

    public UserNotFoundException(final Long userId) {
        super("User with ID " + userId + " not found");
    }

}
