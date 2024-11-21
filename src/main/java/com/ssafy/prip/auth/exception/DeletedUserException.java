package com.ssafy.prip.auth.exception;

public class DeletedUserException extends RuntimeException {
    public DeletedUserException(String msg) {
        super(msg);
    }
}
