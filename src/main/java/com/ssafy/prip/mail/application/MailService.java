package com.ssafy.prip.mail.application;

import jakarta.mail.MessagingException;

public interface MailService {
    /**
     * 이메일 인증을 위한 메일을 전송합니다.
     *
     * @param toEmail 전송할 이메일 주소
     * @return 생성된 인증 토큰
     * @throws MessagingException 이메일 전송 중 오류 발생 시
     */
    void sendAuthenticationCode(String subject, String email);

    String generateRandomCode();
}
