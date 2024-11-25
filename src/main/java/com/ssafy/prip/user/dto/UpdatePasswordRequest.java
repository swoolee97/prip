package com.ssafy.prip.user.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class UpdatePasswordRequest {
    @Email
    @NotBlank
    private String email;

    @NotBlank
    private String code;

    @NotBlank
    private String newPassword;
}