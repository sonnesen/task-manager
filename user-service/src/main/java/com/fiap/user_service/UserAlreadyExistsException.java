package com.fiap.user_service;

public class UserAlreadyExistsException extends RuntimeException {

    public UserAlreadyExistsException(final String email) {
        super("User with email " + email + " already exists.");
    }

}
