package com.heart.domain;

import lombok.Data;

@Data
public class MbtiRecord {
    private int id;
    private int userId;
    private String mbti;
    private String createTime;

}
