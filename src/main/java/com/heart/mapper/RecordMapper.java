package com.heart.mapper;

import com.heart.domain.ChatMsg;
import com.heart.domain.MbtiRecord;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDateTime;
import java.util.List;

@Mapper
public interface RecordMapper {
    //ai对话记录
    @Insert("insert into chat_record (userMessage,chatBack,send_time,user_id) values (#{userMessage},#{chatBack},#{sendTime},#{userId})")
    void chatRecord(String userMessage, String chatBack, LocalDateTime sendTime,int userId);

    @Select("select * from (select * from chat_record where user_id=#{userId} order by id desc limit 10) as sub order by id asc")
    List<ChatMsg> getChat(int userId);

    //mbti记录
    @Insert("insert into mbti_record (user_id,mbti,create_time) values (#{userId},#{alphabet},#{sendTime})")
    void mbtiRecord(int userId,String alphabet,LocalDateTime sendTime);

    @Select("select * from mbti_record where user_id=#{userId} order by id asc")
    List<MbtiRecord> getMbti(int userId);
}
