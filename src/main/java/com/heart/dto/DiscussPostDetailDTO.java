package com.heart.dto;

import lombok.Data;

import java.util.List;

/** 帖子详情DTO */
@Data
public class DiscussPostDetailDTO {

    // 帖子基本信息
    private int id;
    private int userId;
    private String title;
    private String content;
    //private int type;
    //private int status;
    private String createTime;
    private int commentCount;
    //private double score;
    private String mood;

    // 作者信息（避免返回完整User对象，只传前端需要的字段）
    private String authorUsername;
    private String authorAvatarUrl;

    // 点赞信息
    private long likeCount;
    private int likeStatus; // 0-未点赞，1-已点赞

    // 评论列表（包含回复）
    private List<CommentWithReplyDTO> comments;

    // 分页信息（给前端做分页控件用）
    private PageInfoDTO pageInfo;
}
