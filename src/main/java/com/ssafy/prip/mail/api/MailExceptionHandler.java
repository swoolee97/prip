package com.ssafy.prip.mail.api;

import com.ssafy.prip.global.dto.ErrorResponse;
import com.ssafy.prip.mail.exception.InvalidMailException;
import com.ssafy.prip.mail.exception.WrongAuthenticationCodeException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice(basePackageClasses = {MailController.class})
public class MailExceptionHandler {

    @ExceptionHandler({InvalidMailException.class})
    public ResponseEntity<ErrorResponse> handleInvalidMailException(InvalidMailException e) {
        return ResponseEntity.badRequest()
                .body(ErrorResponse.builder()
                        .message(e.getMessage())
                        .build());
    }

    @ExceptionHandler({WrongAuthenticationCodeException.class})
    public ResponseEntity<ErrorResponse> handleWrongAuthenticationCodeException(WrongAuthenticationCodeException e) {
        return ResponseEntity.badRequest()
                .body(ErrorResponse.builder()
                        .message(e.getMessage())
                        .build());
    }

}