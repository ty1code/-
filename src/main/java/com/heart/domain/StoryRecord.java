package com.heart.domain;

import lombok.Data;

@Data
public class StoryRecord {
    private Integer id;
    private int userId;
    private String story;
    private String title;
    private String kind;
    private String time;
    private String userMessage;
}
