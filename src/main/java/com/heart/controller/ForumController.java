package com.heart.controller;

import com.heart.domain.Diary;
import com.heart.domain.Forum;
import com.heart.mapper.ForumMapper;
import com.heart.util.JwtUtls;
import com.heart.util.Result;
import com.heart.util.UserThread;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@Slf4j
@RestController
@CrossOrigin
public class ForumController {
    @Autowired
    private ForumMapper forumMapper;

    @Autowired
    private UserThread userThread;

//    @Autowired
//    HttpServletRequest req;

    //保存论坛信息
    @PostMapping("/saveForum")
    public Result saveForum(@RequestBody Forum forum,HttpServletRequest req){
        //forum.setUserId(userThread.getUserId());
        try{
            //解析token
            String jwt = req.getHeader("token");
            Claims claims = JwtUtls.parseJWT(jwt);

            forum.setUserId((Integer) claims.get("userid"));//将token中的id给Diary对象
            forumMapper.saveForum(forum);
            return Result.success();
        }catch (Exception e){
            return Result.error();
        }
    }
    //获取论坛信息
    @GetMapping("/getForum")
    public Result getDiary(HttpServletRequest req){
        try{
            //解析token
            String jwt = req.getHeader("token");
            Claims claims = JwtUtls.parseJWT(jwt);
            log.info("jwt中的用户ID： {}",claims.get("userid"));

            List<Forum> forumList=forumMapper.getForum((Integer) claims.get("userid"));
            System.out.println("forum:"+forumList);
            return Result.success(forumList);
        }catch (Exception e){
            return Result.error();
        }

    }
}
