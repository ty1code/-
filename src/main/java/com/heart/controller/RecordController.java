package com.heart.controller;

import com.heart.domain.ChatMsg;
import com.heart.domain.MbtiRecord;
import com.heart.mapper.RecordMapper;
import com.heart.util.JwtUtls;
import com.heart.util.Result;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


/***
 * 获取chat聊天记录，获取mbti记录
 */
@RestController
@CrossOrigin
public class RecordController {
    @Autowired
    private RecordMapper recordMapper;
    //获取token并解析，从中获取id

//    @Autowired
//    HttpServletRequest req;

    //获取聊天记录
    @GetMapping("/chatRecord")
    public Result<List<ChatMsg>> getChatRecord(HttpServletRequest req){
        //获取token并解析，从中获取id
        String jwt = req.getHeader("token");
        Claims claims = JwtUtls.parseJWT(jwt);
        System.out.println("解析jwt："+claims);
        System.out.println("token:"+jwt);
        System.out.println("jwt中获取的id："+claims.get("userid"));

        List<ChatMsg> chat=recordMapper.getChat((Integer) claims.get("userid"));
        try{
            return Result.success(chat);
        }catch (Exception e){
            return Result.error(null);
        }

    }

    //获取mbti记录
    @GetMapping("/getMbti")
    public Result<List<MbtiRecord>> getMbti(HttpServletRequest req){

        //获取token并解析，从中获取id
        try{
            String jwt = req.getHeader("token");
            Claims claims = JwtUtls.parseJWT(jwt);
            List<MbtiRecord> chat=recordMapper.getMbti((Integer) claims.get("userid"));
            return Result.success(chat);
        }catch (Exception e){
            return Result.error(null);
        }
    }
}
