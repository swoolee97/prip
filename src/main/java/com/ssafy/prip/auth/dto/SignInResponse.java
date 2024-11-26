package com.ssafy.prip.auth.dto;

import com.ssafy.prip.global.dto.BaseResponse;
import lombok.Getter;
import lombok.experimental.SuperBuilder;

@Getter
@SuperBuilder
public class SignInResponse extends BaseResponse {
    private Long id;
    private String accessToken;
    private String refreshToken;
    private String profileImage;
}
