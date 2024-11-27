package com.ssafy.prip.user.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class UserMyPageResponse {
    private Long userId;
    private String email;
    private String password;
    private String nickname;
    private String profileImage;
}
