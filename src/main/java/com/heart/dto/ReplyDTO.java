package com.heart.dto;

import lombok.Data;

@Data
public class ReplyDTO {
    // 回复基本信息
    private int id;
    private int userId;
    private int entityType;
    private int entityId;
    private int targetId;
    private String content;
    private String createTime;
    private int status;

    // 回复作者信息
    private String authorUsername;
    private String authorAvatarUrl;

    // 被回复人信息（如果targetId不为0）
    private String targetUsername;

    // 点赞信息
    private long likeCount;
    private int likeStatus;
}
