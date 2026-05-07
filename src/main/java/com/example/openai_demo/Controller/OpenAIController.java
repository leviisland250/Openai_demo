package com.example.openai_demo.Controller;

import com.example.openai_demo.dto.ChatCompletionRequest;
import com.example.openai_demo.dto.ChatCompletionResponse;
import com.example.openai_demo.entity.ChatCompletionEntity;
import com.example.openai_demo.service.OpenAIService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Optional;
@RestController // 标记这是一个控制器，且返回值直接作为 JSON
@RequestMapping("/v1") // 基础路径
public class OpenAIController {
    @Autowired
    private OpenAIService openAIService;
    // --- 拦截器/过滤器通常在这里配置，为了简化，我们在每个方法里手动检查 Token --
// 实际开发中应该使用 OncePerRequestFilter 或 HandlerInterceptor
    private ResponseEntity<String> checkAuth(String authHeader) {
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return new ResponseEntity<>("Unauthorized", HttpStatus.UNAUTHORIZED);
        }
        String token = authHeader.substring(7); // 去掉 "Bearer "
        if (!openAIService.validateToken(token)) {
            return new ResponseEntity<>("Invalid Token", HttpStatus.UNAUTHORIZED);
        }
        return null; // 返回 null 表示通过
    }
    // 1. Chat Completions (核心接口)
    @PostMapping("/chat/completions")
    public ResponseEntity<?> createChatCompletion(@RequestHeader(value =
                                                          "Authorization", required = false) String auth,
                                                  @RequestBody ChatCompletionRequest
                                                          request) {
// 鉴权检查
        ResponseEntity<String> authCheck = checkAuth(auth);
        if (authCheck != null) return authCheck;
// 处理业务
        ChatCompletionResponse response = openAIService.processChat(request);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
    // 2. 获取生成结果 (GET /v1/chat/completions/{id})
    @GetMapping("/chat/completions/{id}")
    public ResponseEntity<?> getCompletion(@RequestHeader(value = "Authorization",
                                                   required = false) String auth,
                                           @PathVariable Long id) {
        ResponseEntity<String> authCheck = checkAuth(auth);
        if (authCheck != null) return authCheck;
        Optional<ChatCompletionEntity> entity = openAIService.getHistory(id);
        if (entity.isPresent()) {
            return new ResponseEntity<>(entity.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Not Found", HttpStatus.NOT_FOUND);
        }
    }
    // 3. 删除生成结果 (DELETE /v1/chat/completions/{id})
    @DeleteMapping("/chat/completions/{id}")
    public ResponseEntity<?> deleteCompletion(@RequestHeader(value = "Authorization",
                                                      required = false) String auth,
                                              @PathVariable Long id) {
        ResponseEntity<String> authCheck = checkAuth(auth);
        if (authCheck != null) return authCheck;
        openAIService.deleteHistory(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    // 4. 模型列表 (GET /v1/models)
    @GetMapping("/models")
    public ResponseEntity<?> listModels(@RequestHeader(value = "Authorization",
            required = false) String auth) {
        ResponseEntity<String> authCheck = checkAuth(auth);
        if (authCheck != null) return authCheck;
        // 模拟返回模型列表
        String json = """
            {
              "data": [
                {
                  "id": "gpt-3.5-turbo",
                  "object": "model",
                  "owned_by": "organization-owner"
                }
              ],
              "object": "list"
            }
            """;
        return new ResponseEntity<>(json, HttpStatus.OK);
    }
}

