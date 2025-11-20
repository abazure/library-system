package com.abazure.library.service;

import com.abazure.library.dto.CreateUserRequest;
import com.abazure.library.dto.UpdateUserRequest;
import com.abazure.library.dto.UserResponse;

import java.util.List;

public interface UserService {
    UserResponse create(CreateUserRequest request);
    UserResponse findById(Long id);
    List<UserResponse> findAll();
    UserResponse update(Long id, UpdateUserRequest request);
    int delete(Long id);
}
