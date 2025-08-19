package com.heart.domain;

public class ChatResponse {
    private String content;

    @Override
    public String toString() {
        return "ChatResponse{" +
                "content='" + content + '\'' +
                '}';
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}
