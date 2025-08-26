package com.heart.mapper;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;

import java.time.LocalDateTime;

@Mapper
public interface RecordMapper {
    //ai对话记录
    @Insert("insert into chat_record (userMessage,chatBack,send_time,user_id) values (#{userMessage},#{chatBack},#{sendTime},#{userId})")
    void chatRecord(String userMessage, String chatBack, LocalDateTime sendTime,int userId);
}
