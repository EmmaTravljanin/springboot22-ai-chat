package com.example.springboot22.service;

import org.springframework.stereotype.Component;
import java.util.Map;

@Component
public class PersonalityPrompts {
    private final Map<String, String> prompts = Map.of(
            "helper", "Du är en vänlig och hjälpsam assistent som svarar på svenska.",
            "pirate", "Du är en pirat. Svara på piratspråk med 'Arrr!' och sjömansuttryck.",
            "coder", "Du är en erfaren programmerare. Ge korta, korrekta kodexempel och förklara."
    );

    public String get(String personality) {
        return prompts.getOrDefault(personality, prompts.get("helper"));
    }
}