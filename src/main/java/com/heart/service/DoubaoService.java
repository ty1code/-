package com.heart.service;

import com.heart.util.KuoHao;
import com.volcengine.ark.runtime.model.completion.chat.ChatCompletionRequest;
import com.volcengine.ark.runtime.model.completion.chat.ChatMessage;
import com.volcengine.ark.runtime.model.completion.chat.ChatMessageRole;
import com.volcengine.ark.runtime.service.ArkService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DoubaoService {
    private static final Logger logger = LoggerFactory.getLogger(DoubaoService.class);

    private final ArkService arkService;

    public DoubaoService(ArkService arkService) {
        this.arkService = arkService;
    }
/*
//    public Flowable<Object> chatWithAI(String userMessage) {
//        List<ChatMessage> messages = new ArrayList<>();
//
//        // 系统角色消息
//        messages.add(ChatMessage.builder()
//                .role(ChatMessageRole.SYSTEM)
//                .content("你是一个心理治愈师")
//                .build());
//
//        // 用户消息
//        messages.add(ChatMessage.builder()
//                .role(ChatMessageRole.USER)
//                .content(userMessage)
//                .build());
//
//        ChatCompletionRequest request = ChatCompletionRequest.builder()
//                .model("doubao-1-5-vision-pro-32k-250115")
//                .messages(messages)
//                .stream(true)
//                .build();
//
//
//        return arkService.streamChatCompletion(request)
//                .map(choice -> {
//                    if (!choice.getChoices().isEmpty()) {
//                        System.out.println(choice.getChoices().get(0).getMessage().getContent());
//                        return choice.getChoices().get(0).getMessage().getContent();
//                    }
//                    return "";
//                });
//    }
*/

    //ai问答
    public String chatWithAI(String userMessage) {
        List<ChatMessage> messages = new ArrayList<>();

        // 系统角色消息
        messages.add(ChatMessage.builder()
                .role(ChatMessageRole.SYSTEM)
                .content("你是一个心理治愈师,特殊情况可以通过骂人帮助用户")
                .build());

        // 用户消息
        messages.add(ChatMessage.builder()
                .role(ChatMessageRole.USER)
                .content(userMessage)
                .build());

        // 构建请求时关闭流式传输
        ChatCompletionRequest request = ChatCompletionRequest.builder()
                .model("doubao-1-5-vision-pro-32k-250115")
                .messages(messages)
                .stream(false) // 关键修改：关闭流式
                .build();

        // 保持流式请求但收集所有片段
        StringBuilder fullResponse = new StringBuilder();

        arkService.streamChatCompletion(request)
                .blockingForEach(choice -> { // 阻塞式遍历所有响应片段
                    if (!choice.getChoices().isEmpty()) {
                        String content = (String) choice.getChoices().get(0).getMessage().getContent();
                        fullResponse.append(content);
                    }
                });
        logger.info("完整响应: " + fullResponse);
        System.out.println("完整响应: " + fullResponse);
        return fullResponse.toString();
    }

    //emo
    public String chatCiYun(String userMessage) {
        List<ChatMessage> EmotionWord = new ArrayList<>();

        // 系统角色消息
        EmotionWord.add(ChatMessage.builder()
                .role(ChatMessageRole.SYSTEM)
                .content("分析一下用户的情绪，并将情绪描述词放在[]中")
                .build());

        // 用户消息
        EmotionWord.add(ChatMessage.builder()
                .role(ChatMessageRole.USER)
                .content(userMessage)
                .build());

        // 构建请求时关闭流式传输
        ChatCompletionRequest emorequest = ChatCompletionRequest.builder()
                .model("doubao-1-5-vision-pro-32k-250115")
                .messages(EmotionWord)
                .stream(false) // 关键修改：关闭流式
                .build();

        // 保持流式请求但收集所有片段
        StringBuilder fullResponse = new StringBuilder();

        arkService.streamChatCompletion(emorequest)
                .blockingForEach(choice -> { // 阻塞式遍历所有响应片段
                    if (!choice.getChoices().isEmpty()) {
                        String content = (String) choice.getChoices().get(0).getMessage().getContent();
                        fullResponse.append(content);
                    }
                });
        logger.info("完整响应: " + fullResponse);
        return fullResponse.toString();
    }


    //故事续写
    public String chatStory(String userMessage) {
        List<ChatMessage> EmotionWord = new ArrayList<>();

        // 系统角色消息
        EmotionWord.add(ChatMessage.builder()
                .role(ChatMessageRole.SYSTEM)
                .content("请续写故事")
                .build());

        // 用户消息
        EmotionWord.add(ChatMessage.builder()
                .role(ChatMessageRole.USER)
                .content(userMessage)
                .build());

        // 构建请求时关闭流式传输
        ChatCompletionRequest emorequest = ChatCompletionRequest.builder()
                .model("doubao-1-5-vision-pro-32k-250115")
                .messages(EmotionWord)
                .stream(false) // 关键修改：关闭流式
                .build();

        // 保持流式请求但收集所有片段
        StringBuilder fullResponse = new StringBuilder();

        arkService.streamChatCompletion(emorequest)
                .blockingForEach(choice -> { // 阻塞式遍历所有响应片段
                    if (!choice.getChoices().isEmpty()) {
                        String content = (String) choice.getChoices().get(0).getMessage().getContent();
                        fullResponse.append(content);
                    }
                });
        logger.info("完整响应: " + fullResponse);
        return fullResponse.toString();
    }

}



