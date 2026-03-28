package com.heart.domain;

import lombok.Data;

import java.util.Date;

@Data
public class DiscussPost {
    private int id;
    private int userId;
    private String title;
    private String content;
    private String createTime;
    private int commentCount;
    private String mood;
    private int likeCount;
}
