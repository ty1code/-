package com.heart.domain;

public class ChatMsg {
    private int userId;
    private String userMessage;
    private String chatBack;

    @Override
    public String toString() {
        return "ChatMsg{" +
                "userId=" + userId +
                ", userMessage='" + userMessage + '\'' +
                ", chatBack='" + chatBack + '\'' +
                '}';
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
