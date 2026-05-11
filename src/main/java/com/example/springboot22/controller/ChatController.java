package com.example.springboot22.controller;

import com.example.springboot22.model.ChatRequest;
import com.example.springboot22.model.ChatResponse;
import com.example.springboot22.service.AiService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
public class ChatController {

    private final AiService aiService;

    public ChatController(AiService aiService) {
        this.aiService = aiService;
    }

    @PostMapping("/chat")
    public ResponseEntity<ChatResponse> chat(@RequestBody ChatRequest request) {
        String reply = aiService.getAiReply(
                request.getPersonality(),
                request.getMessage(),
                request.getSessionId()
        );
        return ResponseEntity.ok(new ChatResponse(reply));
    }
}