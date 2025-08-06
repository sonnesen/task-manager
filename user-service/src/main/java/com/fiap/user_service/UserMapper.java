package com.fiap.user_service;

import com.fiap.user_service.users.dto.CreateUserRequestDTO;
import com.fiap.user_service.users.dto.UserDTO;

public class UserMapper {

    private UserMapper() {
        throw new IllegalStateException("Utility class");
    }

    public static User toEntity(final CreateUserRequestDTO createUserRequest) {
        return new User(createUserRequest.getName(), createUserRequest.getEmail());
    }

    public static UserDTO toDTO(final User created) {
        return new UserDTO()
                .id(created.getId())
                .name(created.getName())
                .email(created.getEmail());
    }

}
