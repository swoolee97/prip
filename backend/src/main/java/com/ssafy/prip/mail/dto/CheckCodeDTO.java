package com.ssafy.prip.mail.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class CheckCodeDTO {
    private String email;
    private String code;
}