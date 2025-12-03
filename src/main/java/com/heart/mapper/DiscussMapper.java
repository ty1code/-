package com.heart.mapper;

import com.heart.domain.DiscussPost;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface DiscussMapper {
//    @Insert("insert into forum (user_id,emo,title,text,create_time) values (#{userId},#{emo},#{title},#{text},#{createTime})")
//    void saveForum(Forum forum);
//
//    @Select("select * from forum where user_id=#{userId} order by id asc")
//    List<Forum> getForum(int userId);
    @Insert("insert into discuss_post (user_id,title,content,create_time,mood) values (#{userId},#{title},#{content},#{createTime},#{mood})")
    void saveDiscuss(DiscussPost post);

    @Select("select * from discuss_post")
    List<DiscussPost> getDiscuss();

    @Select("select * from discuss_post where id=#{id}")
    DiscussPost selectDiscussPosts(int id);

    @Update("update discuss_post set comment_count=#{count} where id=#{entityId}")
    void updateCommentCount(int entityId, int count);

}
