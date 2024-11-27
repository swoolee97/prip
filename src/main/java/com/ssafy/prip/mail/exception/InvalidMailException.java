package com.ssafy.prip.mail.exception;

public class InvalidMailException extends RuntimeException {
    public InvalidMailException(String message) {
        super(message);
    }
}