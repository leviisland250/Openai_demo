package com.example.openai_demo;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
public class TestClient {
    public static void main(String[] args) throws Exception {
// 1. 构建 JSON 请求体
        String json = """
{
"model": "gpt-3.5-turbo",
"messages": [{"role": "user", "content": "你好"}]
}
""";
// 2. 创建请求
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("http://localhost:8080/v1/chat/completions"))
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer sk-test-123456") // 必须带 Token
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();
// 3. 发送请求
        HttpClient client = HttpClient.newHttpClient();
        HttpResponse<String> response = client.send(request,
                HttpResponse.BodyHandlers.ofString());
// 4. 打印结果
        System.out.println("状态码: " + response.statusCode());
        System.out.println("返回内容: " + response.body());
    }
}