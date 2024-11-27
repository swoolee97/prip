package com.ssafy.prip.jwt.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class InsertRefreshTokenDto {
    private Long userId;
    private String refreshToken;
}
