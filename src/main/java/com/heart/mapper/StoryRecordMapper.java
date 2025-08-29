package com.heart.mapper;

import com.heart.domain.StoryRecord;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface StoryRecordMapper {
    @Insert("insert into story_record (user_id,kind,title,user_message,story,time) values (#{userId},#{kind},#{title},#{userMessage},#{story},#{time})")
    void saveStory(StoryRecord storyRecord);

    @Select("select * from story_record where user_id=#{userId} order by id asc")
    List<StoryRecord> getStory(int userId);
}
