package com.heart.service.impl;

import com.heart.domain.StoryRecord;
import com.heart.mapper.StoryRecordMapper;
import com.heart.service.RecordService;
import com.heart.util.JwtUtls;
import com.heart.util.Result;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecordServiceImpl implements RecordService {
    @Autowired
    private StringRedisTemplate stringRedisTemplate;

    @Autowired
    private StoryRecordMapper storyRecordMapper;

    @Autowired
    HttpServletRequest req;

    public Result chatRecord(String sa) {
        //String AiMsg= stringRedisTemplate.opsForValue().get();
        return Result.success();
    }

    @Override
    public void saveStory(StoryRecord storyRecord) {
        String jwt = req.getHeader("token");
        Claims claims = JwtUtls.parseJWT(jwt);

        storyRecord.setUserId((int)claims.get("userid"));

        storyRecordMapper.saveStory(storyRecord);
    }

    @Override
    public List<StoryRecord> getStory() {
        String jwt = req.getHeader("token");
        Claims claims = JwtUtls.parseJWT(jwt);


        List<StoryRecord> storyRecords=storyRecordMapper.getStory((int)claims.get("userid"));
        return storyRecords;
    }

    @Override
    public void deleteStory(int id) {
        storyRecordMapper.deleteStory(id);
    }
}
