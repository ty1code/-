package com.heart.mapper;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;

import java.time.LocalDateTime;

@Mapper
public interface RecordMapper {
    @Insert("insert into chat_record (userMessage,chatBack,send_time) values (#{userMessage},#{chatBack},#{sendTime})")
    void chatRecord(String userMessage, String chatBack, LocalDateTime sendTime);
}
