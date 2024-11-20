package com.ssafy.prip.token.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class InsertRefreshTokenDto {
    private Long userId;
    private String refreshToken;
}
