# OpenAI API 兼容服务

## 📖 项目说明

本项目是一个兼容 OpenAI API 规范的后端服务，提供模型推理相关能力。服务支持通过标准的 HTTP 接口接收聊天请求，并返回符合 OpenAI API 格式的响应。

### 核心功能
- ✅ 兼容 OpenAI Chat Completions API 接口规范
- ✅ 支持身份验证（Bearer Token）
- ✅ 支持模拟回复和真实 AI 服务转发两种模式
- ✅ 聊天记录持久化存储（H2 数据库）
- ✅ 支持查询和删除历史记录
- ✅ 支持获取可用模型列表

### 技术栈
- **后端框架**: Spring Boot 3.4.2
- **开发语言**: Java 21
- **数据库**: H2（内存数据库）
- **构建工具**: Maven
- **ORM 框架**: Spring Data JPA

---

## 🏗️ 架构设计简述


### 整体架构
客户端 (TestClient)  
│  
├─ HTTP/JSON ─→ Controller (API 层)  
│ │  
│ ├─ Token 验证  
│ │  
│ ├─ Service (业务逻辑层)  
│ │ │  
│ │ ├─ 模拟回复 (Mock)  
│ │ ├─ OpenAI API (真实转发)  
│ │ │  
│ │ └─ H2 数据库 (持久化)  
│ │  
└─ JSON Response ←─┘
### 目录结构
Openai_demo/  
├── src/  
│ ├── main/  
│ │ ├── java/com/example/openai_demo/  
│ │ │ ├── OpenaiDemoApplication.java # 启动类  
│ │ │ ├── Controller/  
│ │ │ │ ── OpenAIController.java # API 控制器  
│ │ │ ├── service/  
│ │ │ │ └── OpenAIService.java # 业务逻辑层  
│ │ │ ├── dto/  
│ │ │ │ ├── ChatCompletionRequest.java # 请求 DTO  
│ │ │ │ └── ChatCompletionResponse.java # 响应 DTO  
│ │ │ ├── entity/  
│ │ │ │ └── ChatCompletionEntity.java # 实体类  
│ │ │ ── repository/  
│ │ │ ── ChatCompletionRepository.java # 数据访问层  
│ │ └── resources/  
│ │ ├── application.yml # 主配置文件  
│ │ └── application.properties # 属性配置  
│ └── test/java/com/example/openai_demo/  
│ └── TestClient.java # 测试客户端  
├── .gitignore # Git 忽略文件 ── pom.xml # Maven 配置文件  
└── README.md # 项目说明文档
### 目录说明

| 目录/文件 | 说明 |
|---------|------|
| `OpenaiDemoApplication.java` | Spring Boot 启动类，包含 main 方法 |
| `Controller/` | 控制器层，处理 HTTP 请求 |
| `OpenAIController.java` | OpenAI API 接口控制器 |
| `service/` | 业务逻辑层 |
| `OpenAIService.java` | 核心业务逻辑（鉴权、AI 回复生成） |
| `dto/` | 数据传输对象 |
| `ChatCompletionRequest.java` | 聊天请求的数据结构 |
| `ChatCompletionResponse.java` | 聊天响应的数据结构 |
| `entity/` | 数据库实体类 |
| `ChatCompletionEntity.java` | 聊天记录实体，映射到数据库表 |
| `repository/` | 数据访问层（DAO） |
| `ChatCompletionRepository.java` | 数据库操作接口（继承 JpaRepository） |
| `resources/` | 资源文件目录 |
| `application.yml` | 主配置文件（服务器端口、数据库、OpenAI Key） |
| `application.properties` | 属性配置文件 |
| `test/` | 测试代码目录 |
| `TestClient.java` | 测试客户端，用于验证 API 接口 |
| `pom.xml` | Maven 项目配置文件，定义依赖和构建配置 |

### 数据流程
1. **客户端发起请求** → `OpenAIController` 接收
2. **Token 验证** → 验证 Bearer Token 合法性
3. **业务处理** → `OpenAIService` 处理聊天请求
4. **AI 回复生成** → 模拟回复或调用真实 OpenAI API
5. **数据持久化** → 保存到 H2 数据库
6. **返回响应** → 符合 OpenAI API 格式的 JSON

---

## 🔐 鉴权与生成流程说明

### 鉴权机制

#### 1. Token 验证
- **验证方式**: Bearer Token
- **API Key**: `sk-test-123456`（测试密钥）
- **请求头格式**: `Authorization: Bearer sk-test-123456`

#### 2. 鉴权流程
客户端请求  
    ↓  
携带 Header: Authorization: Bearer {token}  
    ↓  
Controller 检查 Token 格式   
    ↓  
Service 验证 Token 是否匹配  
    ↓  
验证通过 → 处理业务  
验证失败 → 返回 401

#### 3. 代码实现
```java
// Controller 层鉴权检查
private ResponseEntity<String> checkAuth(String authHeader) {
    if (authHeader == null || !authHeader.startsWith("Bearer ")) {
        return new ResponseEntity<>("Unauthorized", HttpStatus.UNAUTHORIZED);
    }
    String token = authHeader.substring(7);
    if (!openAIService.validateToken(token)) {
        return new ResponseEntity<>("Invalid Token", HttpStatus.UNAUTHORIZED);
    }
    return null; // 通过
}
```

### 生成流程

#### 模式 A：模拟回复（默认）
用户消息 → 提取内容 → 生成模拟回复 → 构建响应 → 保存数据库 → 返回

#### 模式 B：真实 OpenAI API（可选）
用户消息 → 构建请求 → 调用 OpenAI API → 接收响应 → 保存数据库 → 返回

##  快速启动方式

### 环境要求
- **JDK**: Java 21
- **Maven**: 3.6+
- **IDE**: IntelliJ IDEA

### 步骤 1：克隆项目

git clone https://github.com/your-username/openai-api-compatible-service.git
### 步骤 2：配置项目
编辑 `src/main/resources/application.yml`：

```yaml
server:
  port: 8080 # 服务端口
  
openai:
  api-key: sk-test-123456 # OpenAI API Key
  
spring:
  datasource:
    url: jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1;MODE=MySQL;NON_KEYWORDS=VALUE # 数据库连接地址
    username: sa # 数据库用户名
    password: # 数据库密码
    driver-class-name: org.h2.Driver # 数据库驱动
```
### 步骤 3：启动服务

#### 方式一：使用 Maven
mvn spring-boot:run
#### 方式二：使用 IDE
1. 打开 `OpenaiDemoApplication.java`
2. 右键 → Run 'OpenaiDemoApplication.main()'

### 步骤 4：验证服务
启动成功后，访问：
http://localhost:8080/api/v1/chat/completions
确保服务已正确启动并运行。

 ## 📚 详细文档
- [OpenAI API 官方文档](https://platform.openai.com/docs/api-reference)
- [H2 数据库文档](https://h2database.com/html/tutorial.html)
应返回模型列表 JSON。

---

## 🧪 SDK 测试说明

### 使用内置测试客户端

项目提供了 `TestClient.java` 用于快速测试：
1. 启动服务
2. 运行 `TestClient.java`

#### 2. 获取模型列表
#### 3. 查询历史记录
#### 4. 删除历史记录
### 使用 Postman/Apifox 测试

1. 导入 API 文档（见下一节）
2. 设置请求头：`Authorization: Bearer sk-test-123456`
3. 发送请求查看响应

### 预期响应示例
---

## 🤖 AIGC 使用说明

### AIGC 工具使用情况披露

本项目在开发过程中使用了 AI 辅助工具，以下是详细的使用情况说明：

#### 使用的 AIGC 工具

| 工具名称          | 版本/类型   | 使用场景 |
|---------------|---------|---------|
| 通义灵码 (Lingma) | AI 编程助手 | 代码编写、调试、文档生成 |
| deepseek      | r1      | 技术咨询、代码审查 |

#### AIGC 应用的具体部分

##### 1. **代码编写**（使用比例：约 30-40%）
- **应用场景**：
  - 辅助编写 Spring Boot 基础框架代码
  - 生成 DTO/Entity/Repository 层的样板代码
  - 优化 HTTP 请求处理逻辑
  - 修复编译错误和运行时异常
  
- **具体示例**：
  - ✅ 使用 AI 生成 `OpenAIService` 中调用 OpenAI API 的 HTTP 客户端代码
  - ✅ 使用 AI 修复 `ClosedChannelException` 连接问题
  - ✅ 使用 AI 生成 `application.yml` 配置文件
  
- **人工部分**：
  - 业务逻辑设计和架构规划
  - 鉴权机制实现
  - 数据库表结构设计
  - 代码审查和修改

##### 2. **调试与错误修复**（使用比例：约 50-60%）
- **应用场景**：
  - 分析 `Unsupported class file major version 69` 错误
  - 修复 YAML 配置文件缩进问题
  - 解决 `ConnectException` 连接异常
  - 优化超时设置和异常处理
  
- **具体示例**：
  - ✅ AI 帮助定位 JDK 版本不兼容问题
  - ✅ AI 提供多种解决方案并解释原理
  - ✅ AI 生成错误处理的最佳实践代码

##### 3. **文档编写**（使用比例：约 70-80%）
- **应用场景**：
  - 生成 README.md 文档结构和内容
  - 编写 API 使用说明
  - 创建架构设计图表
  - 撰写技术说明和注释
  
- **具体示例**：
  - ✅ 使用 AI 生成完整的 README 模板
  - ✅ 使用 AI 优化文档结构和表达方式
  - ✅ 使用 AI 生成代码注释

##### 4. **技术咨询**（使用比例：约 80-90%）
- **应用场景**：
  - 查询 Spring Boot 最佳实践
  - 了解 OpenAI API 接口规范
  - 学习 Java HttpClient 使用方法
  - 理解 H2 数据库配置
  
- **具体示例**：
  - ✅ 询问如何接入 OpenAI API
  - ✅ 查询 YAML 配置文件的正确格式
  - ✅ 了解 Maven 依赖管理策略

#### AIGC 未参与的部分

以下核心内容完全由人工完成：

- ✅ **项目需求分析和任务理解**
- ✅ **整体架构设计决策**
- ✅ **业务逻辑的核心设计**（鉴权流程、数据流转）
- ✅ **API Key 的安全策略制定**
- ✅ **数据库实体关系设计**
- ✅ **最终代码审查和验收**
- ✅ **测试验证和运行调试**

#### AIGC 使用的价值与反思

**优势**：
1. ⚡ **提高效率**：快速生成样板代码，节省时间
2. 🎓 **学习辅助**：通过 AI 解释理解技术原理
3. 🔧 **问题定位**：快速发现和修复错误
4. 📝 **文档完善**：生成规范的技术文档

**局限**：
1. ⚠️ **需要人工审查**：AI 生成的代码可能存在逻辑错误或不符合业务需求
2. 🔍 **缺乏全局观**：AI 无法理解完整的项目上下文和业务场景
3. 🎯 **需要明确指令**：AI 的输出质量依赖于提问的准确性
4. 💡 **创新受限**：AI 基于已有知识，难以提供创新性的解决方案

**使用原则**：
- ✅ 将 AI 作为辅助工具，而非替代品
- ✅ 所有 AI 生成的代码都经过人工审查和测试
- ✅ 核心技术逻辑保持人工编写
- ✅ 诚实地披露 AI 使用情况

---


## 📚 API 文档

### 查看 Swagger 文档（可选）

如需生成 Swagger 文档，在 `pom.xml` 中添加依赖：
启动后访问：`http://localhost:8080/swagger-ui.html`

### API 接口列表

| 接口 | 方法 | 路径 | 描述 |
|-----|------|------|------|
| 创建聊天 | POST | `/v1/chat/completions` | 发送聊天请求 |
| 获取记录 | GET | `/v1/chat/completions/{id}` | 查询历史记录 |
| 删除记录 | DELETE | `/v1/chat/completions/{id}` | 删除历史记录 |
| 模型列表 | GET | `/v1/models` | 获取可用模型 |

---

## 📦 项目交付物清单

- [x] 完整源代码（含注释）
- [x] 测试脚本（TestClient.java）
- [x] README 文档（含 AIGC 使用说明）
- [ ] API 文档（Swagger/Apifox 导出，可选）

---

## 📝 常见问题

### 1. 启动报错：Unsupported class file major version
**原因**: JDK 版本不兼容  
**解决**: 使用 Java 21 而不是 Java 25

### 2. 连接失败：ConnectException
**原因**: 服务器未启动  
**解决**: 先启动 Spring Boot 服务，再运行测试客户端

### 3. 鉴权失败：401 Unauthorized
**原因**: Token 不正确  
**解决**: 确保请求头包含 `Authorization: Bearer sk-test-123456`

### 4. H2 数据库查看
访问：`http://localhost:8080/h2-console`  
- JDBC URL: `jdbc:h2:mem:testdb`
- 用户名: `sa`
- 密码: （留空）

---

## 📜 声明

1. **学术诚信**: 本项目如实披露了 AI 工具的使用情况
2. **学习目的**: 使用 AI 辅助是为了提高学习效率，而非替代独立思考
3. **核心能力**: 项目的所有核心技术理解和业务逻辑均由开发者本人掌握

---











