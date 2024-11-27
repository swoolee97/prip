package com.ssafy.prip.auth.dto;

import lombok.Getter;

@Getter
public class SignUpRequest {
    private String email;
    private String password;
    private String nickname;
    private String profileImage;
}
