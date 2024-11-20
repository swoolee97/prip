package com.ssafy.prip.auth.exception;

import com.ssafy.prip.global.message.ExceptionType;

public class InvalidSignInException extends RuntimeException{
    public InvalidSignInException(ExceptionType exceptionType) {
        super(exceptionType.getMessage());
    }
}
