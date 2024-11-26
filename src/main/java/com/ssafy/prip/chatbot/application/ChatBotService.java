package com.ssafy.prip.chatbot.application;

import com.ssafy.prip.chatbot.domain.ChatBotManager;
import com.ssafy.prip.chatbot.dto.ChatBotResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ChatBotService {

    private final ChatBotManager chatBotManager;

    public ChatBotResponse generateAnswer(final String question) {
        return chatBotManager.search(question);
    }
}
