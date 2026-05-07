package com.example.openai_demo.dto;

import java.util.List;

public class ChatCompletionRequest {
    public String model;
    public List<Message> messages;
    
    public static class Message {
        public String role;
        public String content;
    }
}
