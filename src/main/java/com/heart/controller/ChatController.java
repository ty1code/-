package com.heart.controller;

import com.heart.domain.ChatMsg;
import com.heart.mapper.RecordMapper;
import com.heart.service.DoubaoService;
//import com.heart.service.SoundService;
//import com.heart.service.UbSevice;
import com.heart.service.XunfeiService;
import com.heart.util.JwtUtls;
import com.heart.util.KuoHao;
import com.heart.util.Result;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin
public class ChatController {
    @Autowired
    private DoubaoService aiService;

    @Autowired
    private RecordMapper recordMapper;

    //@Autowired
    //private SoundService soundService;

    @Autowired
    private XunfeiService xunfeiService;




    @PostMapping("/chat")
    public Result chat(@RequestBody ChatMsg chatMsg, HttpServletRequest req) throws Exception {

        //获取token并解析，从中获取id
        String jwt = req.getHeader("token");
        Claims claims = JwtUtls.parseJWT(jwt);
        System.out.println("解析jwt："+claims);
        System.out.println("token:"+jwt);
        System.out.println("jwt中获取的id："+claims.get("userid"));


        //把每段对话存起来
        recordMapper.chatRecord(chatMsg.getUserMessage(), null,LocalDateTime.now(),(Integer) claims.get("userid"));
        String chatBack =aiService.chatWithAI(chatMsg.getUserMessage());
        recordMapper.chatRecord(null,chatBack,LocalDateTime.now(),(Integer) claims.get("userid"));
        try{
            xunfeiService.Tts(chatBack);
            return Result.success(chatBack);
        }
        catch (Exception e){
            return Result.error(chatBack,"语音合成错误");
        }


    }

    @PostMapping("/emo")
    public Result emo(@RequestBody ChatMsg chatMsg) throws Exception {
        List<String> result=new ArrayList<>();
        String chatBack =aiService.chatCiYun(chatMsg.getUserMessage());
        result= KuoHao.extractTextInBrackets(chatBack,false);
        try{
            System.out.println(result);
            return Result.success(result);
        }
        catch (Exception e){
            return Result.error(result,"系统错误");
        }
    }

    @PostMapping("/story")
    public Result story(@RequestBody ChatMsg chatMsg) throws Exception {
        List<String> story=new ArrayList<>();
        String chatBack =aiService.chatStory(chatMsg.getUserMessage());
        try{
            System.out.println(story);
            return Result.success(chatBack);
        }
        catch (Exception e){
            return Result.error(chatBack,"系统错误");
        }
    }


    //1.0
//    @PostMapping("/chat")
//    public String chat(@RequestBody String userMessage) throws Exception {
//        //String string = aiService.chatWithAI(userMessage);
//        //System.out.println("con："+string);
//        String chatBack =aiService.chatWithAI(userMessage);
//        SoundService.Tts(chatBack);
//        return chatBack;
//    }

    //2.0
//    @PostMapping("/chat")
//    public Flowable<Object> chat(@RequestBody String userMessage) {
//        //String string = aiService.chatWithAI(userMessage).toString();
//        aiService.chatWithAI(userMessage);
//        System.out.println(string);
//        ubSevice.sound(aiService.chatWithAI(userMessage));
//        return aiService.chatWithAI(userMessage);
//
//    }

//    @GetMapping("/sound")
//    public void sheng(){
//        String string="有什么伤心事都可以给我说";
//        ubSevice.sound(string);
//        System.out.println("sound,okok");
//    }
}
