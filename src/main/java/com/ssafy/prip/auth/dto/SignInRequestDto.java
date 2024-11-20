package com.ssafy.prip.auth.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class SignInRequestDto {
    private String email;
    private String password;
}
