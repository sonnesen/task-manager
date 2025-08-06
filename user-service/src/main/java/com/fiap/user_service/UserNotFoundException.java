package com.fiap.user_service;

public class UserNotFoundException extends RuntimeException {

    public UserNotFoundException(final Long id) {
        super("User with ID " + id + " not found.");
    }

}
