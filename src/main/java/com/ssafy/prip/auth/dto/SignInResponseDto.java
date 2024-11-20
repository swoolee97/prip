package com.ssafy.prip.auth.dto;

import com.ssafy.prip.global.dto.BaseResponse;
import lombok.Builder;
import lombok.Getter;
import lombok.experimental.SuperBuilder;

@Getter
@SuperBuilder
public class SignInResponseDto extends BaseResponse {
    private String profileImage;
    private String accessToken;
    private String refreshToken;
}
