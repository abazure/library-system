package com.abazure.library.dto;

import com.abazure.library.entity.User;

public record UserResponse(
        Long id,
        String name
) {
    public static UserResponse from(User user) {
        return new UserResponse(
                user.getId(),
                user.getName()
        );
    }
}
