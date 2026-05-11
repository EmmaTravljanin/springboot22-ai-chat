package com.example.springboot22.service;

import com.example.springboot22.model.Message;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.*;

@Service
public class AiService {

    private final RestClient restClient;
    private final PersonalityPrompts prompts;
    private final MemoryStore memory;
    private final ObjectMapper objectMapper;

    @Value("${openai.api.key}")
    private String apiKey;

    @Value("${openai.api.url}")
    private String apiUrl;

    @Value("${openai.model}")
    private String model;

    public AiService(PersonalityPrompts prompts, MemoryStore memory) {
        this.prompts = prompts;
        this.memory = memory;
        this.restClient = RestClient.builder().build();
        this.objectMapper = new ObjectMapper();
    }

    @Retryable(
            retryFor = { RuntimeException.class },
            maxAttempts = 3,
            backoff = @Backoff(delay = 1000, multiplier = 2)
    )
    public String getAiReply(String personality, String userMessage, String sessionId) {

        List<Message> history = new ArrayList<>();
        history.add(new Message("system", prompts.get(personality)));

        if (sessionId != null && !sessionId.isBlank()) {
            history.addAll(memory.getHistory(sessionId));
        }

        history.add(new Message("user", userMessage));


        Map<String, Object> requestBody = Map.of(
                "model", model,
                "messages", history
        );


        String rawResponse = restClient.post()
                .uri(apiUrl)
                .header("Authorization", "Bearer " + apiKey)
                .contentType(MediaType.APPLICATION_JSON)
                .body(requestBody)
                .retrieve()
                .onStatus(status -> status.is4xxClientError() || status.is5xxServerError(),
                        (request, response) -> {
                            throw new RuntimeException("API error: " + response.getStatusCode());
                        })
                .body(String.class);


        try {
            JsonNode root = objectMapper.readTree(rawResponse);
            String reply = root.path("choices").get(0).path("message").path("content").asText();

            if (sessionId != null && !sessionId.isBlank()) {
                memory.addMessage(sessionId, new Message("user", userMessage));
                memory.addMessage(sessionId, new Message("assistant", reply));
            }

            return reply;
        } catch (Exception e) {
            throw new RuntimeException("Kunde inte tolka AI-svar: " + e.getMessage(), e);
        }
    }
}