package com.ssafy.prip.auth.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class SignInRequest {
    private String email;
    private String password;
}
