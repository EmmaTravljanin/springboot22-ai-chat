package com.example.springboot22.model;

import lombok.Data;

@Data
public class ChatRequest {

    private String personality;
    private String message;
    private String sessionId;
}