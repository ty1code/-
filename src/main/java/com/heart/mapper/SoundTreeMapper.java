package com.heart.mapper;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface SoundTreeMapper {
    @Insert("insert into sound_record (sound_path,user_id) values (#{soundPath},#{userId})")
    void intoSoundTree(String soundPath,int userId);
}
