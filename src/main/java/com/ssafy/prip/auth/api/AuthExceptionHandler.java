package com.ssafy.prip.auth.api;

import com.ssafy.prip.auth.exception.DuplicatedEmailException;
import com.ssafy.prip.auth.exception.InvalidSignInException;
import com.ssafy.prip.global.dto.ErrorResponse;
import com.ssafy.prip.global.message.ExceptionMessage;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice(basePackageClasses = {AuthController.class})
public class AuthExceptionHandler {

    @ExceptionHandler(DuplicatedEmailException.class)
    public ResponseEntity<?> handleDuplicatedEmailException(DuplicatedEmailException e) {
        return new ResponseEntity<>(ErrorResponse.builder()
                .message(ExceptionMessage.EMAIL_ALREADY_REGISTERED)
                .build(), HttpStatus.CONFLICT);
    }

    @ExceptionHandler(InvalidSignInException.class)
    public ResponseEntity<?> handleInvalidSignUpException(InvalidSignInException e) {
        return new ResponseEntity(ErrorResponse.builder()
                .message(ExceptionMessage.INVALID_SIGN_IN_CREDENTIALS)
                .build(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler({AuthenticationException.class})
    public ResponseEntity handleBadCredentialsException(AuthenticationException e) {
        return new ResponseEntity(ErrorResponse.builder()
                .message(e.getMessage())
                .build(), HttpStatus.UNAUTHORIZED);
    }
}
