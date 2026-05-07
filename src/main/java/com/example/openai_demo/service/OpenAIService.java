package com.example.openai_demo.service;
import com.example.openai_demo.dto.ChatCompletionRequest;
import com.example.openai_demo.dto.ChatCompletionResponse;
import com.example.openai_demo.entity.ChatCompletionEntity;
import com.example.openai_demo.repository.ChatCompletionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Collections;
import java.util.Optional;
@Service
public class OpenAIService {
    @Autowired
    private ChatCompletionRepository repository;
    // 模拟的 API Key (考核要求)
    private static final String API_KEY = "sk-test-123456";
    // 鉴权方法
    public boolean validateToken(String token) {
        return API_KEY.equals(token);
    }
    // 核心：处理聊天请求
    public ChatCompletionResponse processChat(ChatCompletionRequest request) {
// 1. 获取用户输入
        String userPrompt = request.messages.get(0).content;
// 2. 模拟 AI 回复 (这里可以是回显，也可以是固定模板)
        String mockResponse = "收到你的消息: " + userPrompt + " (这是模拟的AI回复)";
// 3. 构建返回对象
        ChatCompletionResponse response = new ChatCompletionResponse();
        response.id = "chatcmpl-" + System.currentTimeMillis();
        response.created = System.currentTimeMillis() / 1000;
        response.model = request.model;
        ChatCompletionResponse.Message msg = new ChatCompletionResponse.Message();
        msg.content = mockResponse;
        ChatCompletionResponse.Choice choice = new ChatCompletionResponse.Choice();
        choice.index = 0;
        choice.message = msg;
        response.choices = Collections.singletonList(choice);
// 4. 保存到数据库 (考核要求：生成结果管理)
        ChatCompletionEntity entity = new ChatCompletionEntity();
        entity.setModel(request.model);
        entity.setPrompt(userPrompt);
        entity.setResponse(mockResponse);
        repository.save(entity);
        return response;
    }
    // 获取历史记录
    public Optional<ChatCompletionEntity> getHistory(Long id) {
        return repository.findById(id);
    }
    // 删除记录
    public void deleteHistory(Long id) {
        repository.deleteById(id);
    }
}