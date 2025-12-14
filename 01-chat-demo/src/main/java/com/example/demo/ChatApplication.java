package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ChatApplication {

    public static void main(String[] args) {
        System.out.println("GROQ_API_KEY:" + System.getenv("GROQ_API_KEY"));
        SpringApplication.run(ChatApplication.class, args);
    }

}
