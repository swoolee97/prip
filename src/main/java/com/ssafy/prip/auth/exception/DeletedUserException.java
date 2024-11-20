package com.ssafy.prip.auth.exception;

import com.ssafy.prip.global.message.ExceptionType;

public class DeletedUserException extends RuntimeException {
    public DeletedUserException(ExceptionType exceptionType) {
        super(exceptionType.getMessage());
    }
}
