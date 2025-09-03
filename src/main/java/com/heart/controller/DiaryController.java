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

    //保存情绪日记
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
    //获取情绪日记
    @GetMapping("/getDiary")
    public Result getDiary(HttpServletRequest req){
        try{
            //解析token
            String jwt = req.getHeader("token");
            Claims claims = JwtUtls.parseJWT(jwt);
            List<Diary> diaryList=diaryMapper.getDiary((int)claims.get("userid"));
            System.out.println(diaryList.get(0).getTime());
            return Result.success(diaryList);
        }catch (Exception e){
            return Result.error();
        }

    }
}
