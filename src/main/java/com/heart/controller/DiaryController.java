package com.heart.controller;

import com.heart.domain.Diary;
import com.heart.mapper.DiaryMapper;
import com.heart.util.JwtUtls;
import com.heart.util.Result;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
public class DiaryController {
    @Autowired
    DiaryMapper diaryMapper;

//    @Autowired
//    HttpServletRequest req;

    @PostMapping("/saveDiary")
    public Result saveDiary(@RequestBody Diary diary,HttpServletRequest req){
        try{
            //解析token
            String jwt = req.getHeader("token");
            Claims claims = JwtUtls.parseJWT(jwt);

            diary.setUserId((Integer) claims.get("userid"));//将token中的id给Diary对象
            diaryMapper.saveDiary(diary);
            return Result.success();
        }catch (Exception e){
            return Result.error();
        }
    }

    @GetMapping("/getDiary")
    public Result getDiary(HttpServletRequest req){
        try{
            //解析token
            String jwt = req.getHeader("token");
            Claims claims = JwtUtls.parseJWT(jwt);
            List<Diary> diaryList=diaryMapper.getDiary((int)claims.get("userid"));
            return Result.success(diaryList);
        }catch (Exception e){
            return Result.error();
        }

    }
}
