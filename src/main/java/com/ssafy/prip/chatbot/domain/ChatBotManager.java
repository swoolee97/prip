package com.ssafy.prip.chatbot.domain;

import com.ssafy.prip.chatbot.dto.ChatBotResponse;

public interface ChatBotManager {
    ChatBotResponse search(String question);
}
