package com.abazure.library.exception;

import jakarta.annotation.Resource;

public enum ErrorCode {
    //COMMON ERRORS
    INTERNAL_SERVER_ERROR,
    VALIDATION_ERROR,
    NOT_FOUND,
    METHOD_NOT_ALLOWED,

    //USER ERRORS
    USER_NOT_FOUND,
    USER_ALREADY_EXISTS,

    //BOOK ERRORS
    BOOK_NOT_FOUND,
}
