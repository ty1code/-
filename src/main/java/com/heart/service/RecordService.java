package com.heart.service;

import com.heart.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class RecordService{
    @Autowired
    private StringRedisTemplate stringRedisTemplate;
    public Result chatRecord(String sa) {
        //String AiMsg= stringRedisTemplate.opsForValue().get();
        return Result.success();
    }

}
