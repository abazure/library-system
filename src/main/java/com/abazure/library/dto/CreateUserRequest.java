package com.abazure.library.dto;

import jakarta.validation.constraints.NotBlank;

public record CreateUserRequest(
        @NotBlank  String name
) {
}
