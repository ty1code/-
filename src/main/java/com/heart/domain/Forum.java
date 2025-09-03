package com.heart.domain;

import lombok.Data;

@Data
public class Forum {
    private Integer id;
    private int userId;
    private String emo;
    private String title;
    private String text;
    private int like;
    private String createTime;
}
