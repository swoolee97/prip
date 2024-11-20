package com.ssafy.prip.global.message;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ExceptionType {
    // Auth
    // 로그인
    INVALID_SIGN_IN_CREDENTIALS("아이디 또는 비밀번호를 잘못 입력했습니다."),
    DELETED_USER_FAILED("탈퇴한 회원입니다."),
    LOGIN_FAILED("로그인 중 오류가 발생했습니다. 잠시 후 다시 시도해주세요."),

    // 로그아웃
    LOGOUT_FAILED("로그아웃 중 오류가 발생했습니다. 잠시 후 다시 시도해주세요."),

    // 회원가입
    USERNAME_ALREADY_EXISTS("이미 존재하는 닉네임입니다."),
    EMAIL_ALREADY_REGISTERED("이미 등록된 이메일입니다."),
    REGISTRATION_FAILED("회원가입 중 오류가 발생했습니다. 잠시 후 다시 시도해주세요."),

    // 회원탈퇴
    ACCOUNT_DELETION_FAILED("회원탈퇴 중 오류가 발생했습니다. 잠시 후 다시 시도해주세요."),
    UNAUTHORIZED_ACCESS("로그인이 필요한 서비스입니다."),

    // 공통 (500 error)
    INTERNAL_SERVER_ERROR("An unexpected error occurred. Please try again later.");

    private final String message;
}
