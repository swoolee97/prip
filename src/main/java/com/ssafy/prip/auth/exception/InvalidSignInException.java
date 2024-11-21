package com.ssafy.prip.auth.exception;

public class InvalidSignInException extends RuntimeException {
    public InvalidSignInException(String msg) {
        super(msg);
    }
}
