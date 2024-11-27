package com.ssafy.prip.chatbot.api;

import com.ssafy.prip.chatbot.application.ChatBotService;
import com.ssafy.prip.chatbot.dto.ChatBotResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/chatbot")
public class ChatBotController {

    private final ChatBotService chatBotService;

    @PostMapping("/search")
    public ResponseEntity<ChatBotResponse> call(@RequestBody String question) {
        ChatBotResponse response = chatBotService.generateAnswer(question);
        return ResponseEntity.ok().body(response);
    }

}
