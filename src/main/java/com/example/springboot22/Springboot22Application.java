package com.example.springboot22;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.retry.annotation.EnableRetry;

@SpringBootApplication
@EnableRetry
public class Springboot22Application {
    public static void main(String[] args) {
        SpringApplication.run(Springboot22Application.class, args);
    }
}