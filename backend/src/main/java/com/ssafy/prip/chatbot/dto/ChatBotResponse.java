package com.ssafy.prip.chatbot.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class ChatBotResponse {
    private String answer;
}
