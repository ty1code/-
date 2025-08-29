package com.heart.domain;

import lombok.Data;

import java.time.LocalDateTime;
@Data
public class Diary {
    private Integer id;
    private int userId;
    private String time;
    private String address;
    private String weather;
    private String emo;
    private String text;
}
