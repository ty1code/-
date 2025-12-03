package com.heart.domain;

import lombok.Data;

@Data
public class Comment {
    private int id;
    private int userId;
    private int entityId;//评论的目标的id (帖子id或评论id)
    private int targetuserId;//目标用户的id (评论的评论即回复时候用)
    private int entityType;//评论的目标的类型 1-帖子(跟在帖子下面) 2-评论(回复，评论下面的评论)
    private String content;
    private String createTime;
}
