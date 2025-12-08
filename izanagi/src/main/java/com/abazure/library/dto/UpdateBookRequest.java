package com.abazure.library.dto;

import jakarta.validation.constraints.NotBlank;

public record UpdateBookRequest(
         String title,
         String author
) {
}
