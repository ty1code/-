package com.heart.domain;

import java.time.LocalDateTime;

public class ChatMsg {
    private int id;
    private int userId;
    private String userMessage;
    private String chatBack;
    private LocalDateTime sendTime;
    private String emo;

    @Override
    public String toString() {
        return "ChatMsg{" +
                "id=" + id +
                ", userId=" + userId +
                ", userMessage='" + userMessage + '\'' +
                ", chatBack='" + chatBack + '\'' +
                ", sendTime=" + sendTime +
                ", emo='" + emo + '\'' +
                '}';
    }

    public LocalDateTime getSendTime() {
        return sendTime;
    }

    public void setSendTime(LocalDateTime sendTime) {
        this.sendTime = sendTime;
    }

    public String getEmo() {
        return emo;
    }

    public void setEmo(String emo) {
        this.emo = emo;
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
}
