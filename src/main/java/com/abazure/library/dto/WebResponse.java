package com.abazure.library.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record WebResponse<T>(
        String message,
        T data
) {
}

