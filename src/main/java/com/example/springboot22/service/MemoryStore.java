package com.example.springboot22.service;

import com.example.springboot22.model.Message;
import org.springframework.stereotype.Component;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class MemoryStore {
    private final Map<String, List<Message>> sessions = new ConcurrentHashMap<>();
    private static final int MAX_MESSAGES = 20;

    public List<Message> getHistory(String sessionId) {
        return sessions.getOrDefault(sessionId, new ArrayList<>());
    }

    public void addMessage(String sessionId, Message msg) {
        sessions.computeIfAbsent(sessionId, k -> new ArrayList<>()).add(msg);

        List<Message> history = sessions.get(sessionId);
        while (history.size() > MAX_MESSAGES) {
            history.remove(0);
        }
    }
}