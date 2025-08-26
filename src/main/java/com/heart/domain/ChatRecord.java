package com.heart.domain;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.LocalDateTime;

public class ChatRecord {
    private int id;
    private int userId;
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private String userMessage;
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private String chatBack;
    private LocalDateTime sendTime;

    @Override
    public String toString() {
        return "ChatRecord{" +
                "id=" + id +
                ", userId=" + userId +
                ", userMessage='" + userMessage + '\'' +
                ", chatBack='" + chatBack + '\'' +
                ", sendTime=" + sendTime +
                '}';
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getUserMessage() {
        return userMessage;
    }

    public void setUserMessage(String userMessage) {
        this.userMessage = userMessage;
    }

    public String getChatBack() {
        return chatBack;
    }

    public void setChatBack(String chatBack) {
        this.chatBack = chatBack;
    }

    public LocalDateTime getSendTime() {
        return sendTime;
    }

    public void setSendTime(LocalDateTime sendTime) {
        this.sendTime = sendTime;
    }
}
