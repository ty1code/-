package com.heart.controller;

import com.heart.domain.StoryRecord;
import com.heart.service.RecordService;
import com.heart.service.impl.DoubaoService;
import com.heart.util.JwtUtls;
import com.heart.util.Result;
import io.jsonwebtoken.Claims;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@CrossOrigin
public class StoryController {

    @Autowired
    private RecordService recordService;

    @Autowired
    private DoubaoService aiService;

    @PostMapping("/saveStory")
    public Result story(@RequestBody StoryRecord storyRecord) throws Exception {

        String chatBack =aiService.chatStory(storyRecord.getUserMessage());
        storyRecord.setStory(chatBack);
        recordService.saveStory(storyRecord);
        try{

            return Result.success(chatBack);
        }
        catch (Exception e){
            return Result.error(chatBack,"系统错误");
        }
    }

    @GetMapping("/getStory")
    public Result getStory(){
        try{


            //获取所有记录
            return Result.success(recordService.getStory());
        }catch (Exception e){
            return Result.error();
        }
    }
}
