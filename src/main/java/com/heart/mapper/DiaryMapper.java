package com.heart.mapper;

import com.heart.domain.Diary;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface DiaryMapper {
    @Insert("insert into diary_record (user_id,time,address,weather,emo,text) values (#{userId},#{time},#{address},#{weather},#{emo},#{text})")
    void saveDiary(Diary diary);

    @Select("select * from diary_record where user_id=#{userId} order by id asc")
    List<Diary> getDiary(int userId);
}
