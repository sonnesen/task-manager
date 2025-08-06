package com.fiap.user_service;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.fiap.user_service.users.dto.CreateUserRequestDTO;
import com.fiap.user_service.users.dto.PaginatedResultDTO;
import com.fiap.user_service.users.dto.UpdateUserRequestDTO;
import com.fiap.user_service.users.dto.UserDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class UserService {

    private final UserRepository userRepository;

    public UserDTO createUser(final CreateUserRequestDTO createUserRequest) {
        if (userRepository.existsByEmail(createUserRequest.getEmail())) {
            log.warn("User with email {} already exists", createUserRequest.getEmail());
            throw new UserAlreadyExistsException(createUserRequest.getEmail());
        }

        final var toCreate = UserMapper.toEntity(createUserRequest);
        final var created = userRepository.save(toCreate);

        return UserMapper.toDTO(created);
    }

    public void deleteUserById(final Long id) {
        userRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public PaginatedResultDTO getAllUsers(final Integer page, final Integer size,
                                          final String sort, final String name,
                                          final String email) {
        final var sortParams = sort.split(",");
        final var sortField = sortParams[0];
        final var sortDirection = sortParams[1];
        final var pageable = PageRequest.of(page,
            size, Sort.by(Sort.Direction.fromString(sortDirection), sortField));
        final var specification = UserSpecification.create(name, email);
        final var users = userRepository.findAll(specification, pageable);
        final var totalElements = users.getTotalElements();
        final var totalPages = users.getTotalPages();
        final var userDTOs = users.getContent().stream()
                .map(UserMapper::toDTO)
                .toList();
        return new PaginatedResultDTO()
            .page(page)
            .size(size)
            .totalElements(totalElements).totalPages(totalPages).content(userDTOs);
    }

    @Transactional(readOnly = true)
    public UserDTO getUserById(final Long id) {
        return userRepository.findById(id)
                .map(UserMapper::toDTO)
                .orElseThrow(() -> new UserNotFoundException(id));
    }

    public UserDTO updateUserById(final Long id, final UpdateUserRequestDTO updateUserRequest) {
        final var userToUpdate = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));

        userToUpdate.setName(updateUserRequest.getName());
        userToUpdate.setEmail(updateUserRequest.getEmail());

        final var updated = userRepository.save(userToUpdate);

        return UserMapper.toDTO(updated);
    }
}
