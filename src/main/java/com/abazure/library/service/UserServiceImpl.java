package com.abazure.library.service;

import com.abazure.library.dto.CreateUserRequest;
import com.abazure.library.dto.UpdateUserRequest;
import com.abazure.library.dto.UserResponse;
import com.abazure.library.entity.User;
import com.abazure.library.exception.ConflictException;
import com.abazure.library.exception.ErrorCode;
import com.abazure.library.exception.NotFoundException;
import com.abazure.library.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public UserResponse create(CreateUserRequest request) {

        userRepository.findByName(request.name()).ifPresent(user -> {
            throw new ConflictException(
                    ErrorCode.USER_ALREADY_EXISTS.name(),
                    "User with name " + request.name() + " already exists"
            );
        });
        User user = User.builder().
                name(request.name()).
                build();
        User savedUser = userRepository.save(user);
        return UserResponse.from(savedUser);
    }

    @Override
    public UserResponse findById(Long id) {
        Optional<User> userOpt = userRepository.findById(id);
        if (userOpt.isEmpty()) {
            throw new NotFoundException(
                    ErrorCode.USER_NOT_FOUND.name(),
                    "User with id " + id + " not found"
            );
        }
        return UserResponse.from(userOpt.get());
    }

    @Override
    public List<UserResponse> findAll() {
        List<User> users = userRepository.findAll();
        return users.stream()
                .map(UserResponse::from)
                .toList();
    }

    @Override
    public UserResponse update(Long id, UpdateUserRequest request) {
        var user = userRepository.findById(id);
        if (user.isEmpty()) {
            throw new NotFoundException(
                    ErrorCode.USER_NOT_FOUND.name(),
                    "User with id " + id + " not found"
            );
        }

        if (userRepository.findByName(request.name()).isPresent()) {
            throw new ConflictException(
                    ErrorCode.USER_ALREADY_EXISTS.name(),
                    "User with name " + request.name() + " already exists"
            );
        }
        User updatedUser = user.get();
        updatedUser.setName(request.name());
        User savedUser = userRepository.save(updatedUser);
        return UserResponse.from(savedUser);
    }

    @Override
    public int delete(Long id) {
        var user = userRepository.findById(id);
        if (user.isEmpty()) {
            throw new NotFoundException(
                    ErrorCode.USER_NOT_FOUND.name(),
                    "User with id " + id + " not found"
            );
        }
        userRepository.deleteById(id);
        return 1;
    }
}
