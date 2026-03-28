

# Heart

一个基于 Spring Boot 的社交情感平台，提供日记、论坛、AI聊天、MBTI心理测试、天气查询等功能。

## 项目简介

Heart 是一个综合性的社交与情感分析平台，采用微服务架构设计，集成了多种现代化技术栈，为用户提供情感记录、社交互动、AI 智能对话等服务。

## 技术栈

- **后端框架**: Spring Boot
- **数据库**: MySQL + Redis
- **搜索引擎**: Elasticsearch
- **AI 服务**: 科大讯飞语音合成、字节跳动火山引擎（豆宝）
- **天气 API**: 高德地图天气服务
- **构建工具**: Maven

## 功能模块

### 👤 用户系统
- 用户注册与登录
- 个人资料管理
- 头像上传
- 密码修改

### 📝 日记系统
- 日记撰写与保存
- 天气、位置、情绪关联
- 历史日记查看

### 💬 社区论坛
- 帖子发布与浏览
- 评论与回复
- 点赞功能
- 心情标签

### 🤖 AI 智能服务
- 智能聊天机器人（豆宝 AI）
- 情感分析
- 故事创作
- 语音合成（科大讯飞）

### 🧠 心理测试
- MBTI 人格测试
- 测试结果记录

### 🌤️ 天气服务
- 实时天气查询
- 天气预报

### 🎵 声音树
- 音频文件管理
- 用户声音空间

## 项目结构

```
src/main/java/com/heart/
├── config/          # 配置类
├── controller/     # 控制器
├── domain/         # 实体类
├── dto/            # 数据传输对象
├── event/          # 事件处理
├── interceptor/    # 拦截器
├── mapper/         # 数据访问层
├── service/        # 业务逻辑
└── util/           # 工具类
```

## 快速开始

### 环境要求
- JDK 1.8+
- Maven 3.0+
- MySQL 5.7+
- Redis

### 配置说明

在 `src/main/resources/application.yml` 中配置以下信息：

```yaml
# 数据库配置
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/heart
    username: root
    password: your_password

# Redis 配置
  redis:
    host: localhost
    port: 6379

```

## API 接口概览

| 模块 | 路径 | 说明 |
|------|------|------|
| 用户 | `/login`, `/register`, `/personal` | 登录注册 |
| 日记 | `/saveDiary`, `/getDiary` | 日记管理 |
| 论坛 | `/list`, `/addDiscussPost` | 帖子管理 |
| 聊天 | `/chat`, `/emo` | AI 对话 |
| MBTI | `/mbtique`, `/answer` | 心理测试 |
| 天气 | `/weather/realtime`, `/weather/forecast` | 天气查询 |
| 音频 | `/audio/{fileName}`, `/saveSound` | 音频处理 |

## 许可证

本项目仅供学习交流使用。