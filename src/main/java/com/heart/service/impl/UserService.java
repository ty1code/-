package com.heart.service.impl;

import com.heart.domain.User;
import com.heart.mapper.UserMapper;
import com.heart.util.RedisKeyUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
@Slf4j
public class UserService {

    @Autowired
    private RedisTemplate redisTemplate;

    @Autowired
    UserMapper userMapper;
    public boolean login(String name,String password){
        User user=userMapper.login(name);
        if (user!=null&&user.getPassword().equals(password)){
            return true;
        }

        return false;
    }

    public boolean regNum(String name){
        int num= userMapper.num(name);
        System.out.println(num);
        if(num==0) return true;

        return false;
    }

    public boolean password(String name,String password,int userId){
        if(userMapper.password(name, password,userId) == 1){
            return true;
        }
        return false;
    }

    public User findUserById(int id) {
//        return userMapper.selectById(id);
        User user = getCache(id);//从缓存里拿数据
        if (user == null) {
            user = initCache(id);
        }
        return user;
    }

    // 1.优先从缓存中取值
    private User getCache(int userId) {
        String redisKey = RedisKeyUtil.getUserKey(userId);
        System.out.println("redisKey:"+redisKey);
        User user = (User) redisTemplate.opsForValue().get(redisKey);
        //System.out.println("redis中user:"+user.getName());
        return user;
    }

    // 2.取不到时初始化缓存数据
    private User initCache(int userId) {
        User user = userMapper.selectById(userId);
        String redisKey = RedisKeyUtil.getUserKey(userId);
        System.out.println("redisKey:"+redisKey);
        System.out.println("user:"+user);
        log.info("初始化用户缓存:{}",redisKey);
        log.info("初始化用户缓存的value:{}",user);
        redisTemplate.opsForValue().set(redisKey, user, 3600, TimeUnit.SECONDS);
        return user;
    }

    // 3.数据变更时清除缓存数据
    public void clearCache(int userId) {
        String redisKey = RedisKeyUtil.getUserKey(userId);
        redisTemplate.delete(redisKey);
    }

}
