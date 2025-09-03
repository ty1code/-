package com.heart.mapper;

import com.heart.domain.Forum;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ForumMapper {
    @Insert("insert into forum (user_id,emo,title,text,create_time) values (#{userId},#{emo},#{title},#{text},#{createTime})")
    void saveForum(Forum forum);

    @Select("select * from forum where user_id=#{userId} order by id asc")
    List<Forum> getForum(int userId);

}
