package com.ssafy.prip.auth.exception;

import com.ssafy.prip.global.message.ExceptionType;

public class DuplicatedEmailException extends RuntimeException{
    public DuplicatedEmailException(ExceptionType exceptionType) {
        super(exceptionType.getMessage());
    }
}