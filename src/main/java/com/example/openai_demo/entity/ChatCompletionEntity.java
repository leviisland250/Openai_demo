package com.example.openai_demo.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity
@Table(name = "chat_completions")
public class ChatCompletionEntity {
    @Id // 主键
    @GeneratedValue(strategy = GenerationType.IDENTITY) // 自增
    private Long id;
    private String model; // 模型名称，如 gpt-3.5-turbo
    private String prompt; // 用户输入的内容
    private String response; // 模型返回的内容
    private LocalDateTime createdAt; // 创建时间
    // 构造函数
    public ChatCompletionEntity() {
        this.createdAt = LocalDateTime.now();
    }
    // Getters and Setters (如果用了 Lombok，可以用 @Data 注解代替)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    public String getPrompt() { return prompt; }
    public void setPrompt(String prompt) { this.prompt = prompt; }
    public String getResponse() { return response; }
    public void setResponse(String response) { this.response = response; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}