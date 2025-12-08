package com.abazure.library.dto;

public record ErrorResponse(
        String errors,
        String message
) {
}
