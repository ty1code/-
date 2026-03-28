package com.heart.dto;

import lombok.Data;

import java.util.List;

/** 带回复的评论DTO */
@Data
public class CommentWithReplyDTO {
    // 评论基本信息
    private int id;
    private int userId;
    private int entityType;
    private int entityId;
    private int targetId;
    private String content;
    private String createTime;
    private int status;

    // 评论作者信息
    private String authorUsername;
    private String authorAvatarUrl;

    // 点赞信息
    private long likeCount;
    private int likeStatus;

    // 回复列表
    private List<ReplyDTO> replys;

    // 回复总数
    private int replyCount;
}
