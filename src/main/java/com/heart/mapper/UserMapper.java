package com.heart.mapper;

import com.heart.domain.FeedBack;
import com.heart.domain.User;
import com.tencentcloudapi.tiw.v20190919.models.UserListItem;
import org.apache.ibatis.annotations.*;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Mapper
public interface UserMapper {

    @Select("select * from user where name=#{name}")
    User login(String name);

    @Select("select COUNT(*) from user where name=#{name}")
    int num(String name);

    @Insert("insert into user (name,password) values(#{name},#{password})")
    int register(String name,String password);

    @Update("update user set password=#{password},name=#{name} where id=#{userId}")
    int password(String name,String password,int userId);

    @Update("update user set headerUrl=#{headerUrl} where id=#{id}")
    void header(String headerUrl,String id);

    @Update("UPDATE user" +
            "        SET name = #{name}," +
            "            sex = #{sex}," +
            "            birdate = #{birdate}," +
            "            num = #{num}," +
            "            address = #{address}" +
            "        WHERE id = #{id} ")
    int personal(User user);

    @Select("SELECT num,address,birdate,name,sex,headerUrl FROM user WHERE id = #{id}")
    List<User> getPersonal(int id);

    @Insert("insert into feedback (name,num,email,text,date) values (#{name},#{num},#{email},#{text},#{date})")
    void feedback(FeedBack feedBack);

    @Select("select id from user where name=#{name}")
    Integer getId(String name);

    @Select("select headerUrl,name from user where id=#{id}")
    User gerHeader(int id);

    @Select("select * from user where id=#{userId}")
    User selectById(int userId);
}
