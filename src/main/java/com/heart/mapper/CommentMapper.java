package com.heart.mapper;

import com.heart.domain.Comment;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface CommentMapper {

    @Insert("insert into comment (user_id,entity_id,targetuser_id,entity_type,content,create_time) values (#{userId},#{entityId},#{targetuserId},#{entityType},#{content},#{createTime})")
    void insertComment(Comment comment);

    @Select("select * from comment where entity_type=#{entityTypePost} and entity_id=#{id} order by id asc limit #{offset},#{pageSize}")
    List<Comment> selectCommentsByEntity(int entityTypePost, int id, int offset, int pageSize);

    @Select("select count(*) from comment where entity_type=#{entityTypeComment} and entity_id=#{id}")
    int selectCommentCount(int entityTypeComment, int id);

    @Select("select * from comment where id=#{id}")
    Comment findCommentById(int id);

    @Select("select count(*) from comment where entity_type=#{entityType} and entity_id=#{entityId}")
    int selectCountByEntity(int entityType, int entityId);
}
