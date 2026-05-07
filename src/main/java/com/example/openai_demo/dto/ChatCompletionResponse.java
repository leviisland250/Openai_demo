package com.example.openai_demo.dto;

import java.util.List;

public class ChatCompletionResponse {
    public String id;
    public String object = "chat.completion";
    public long created;
    public String model;
    public List<Choice> choices;
    
    public static class Choice {
        public int index;
        public Message message;
        public String finish_reason = "stop";
    }
    
    public static class Message {
        public String role = "assistant";
        public String content;
    }
}
