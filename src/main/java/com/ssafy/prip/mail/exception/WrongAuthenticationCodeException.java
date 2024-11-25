package com.ssafy.prip.mail.exception;

public class WrongAuthenticationCodeException extends RuntimeException {
    public WrongAuthenticationCodeException(String message) {
        super(message);
    }
}