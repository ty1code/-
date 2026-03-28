package com.heart.controller;

import com.heart.domain.StoryRecord;
import com.heart.mapper.StoryRecordMapper;
import com.heart.service.RecordService;
import com.heart.service.impl.DoubaoService;
import com.heart.util.JwtUtls;
import com.heart.util.Result;
import io.jsonwebtoken.Claims;
import org.apache.ibatis.annotations.Delete;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin
public class StoryController {

    @Autowired
    private RecordService recordService;

    @Autowired
    private DoubaoService aiService;

    @Autowired
    private StoryRecordMapper storyRecordMapper;

    @PostMapping("/saveStory")
    public Result story(@RequestBody StoryRecord storyRecord) throws Exception {

        String chatBack =aiService.chatStory(storyRecord.getUserMessage());
        storyRecord.setStory(chatBack);
        recordService.saveStory(storyRecord);
        int id=storyRecordMapper.storyId(storyRecord.getUserId());

        Map map=new HashMap<>();
        map.put("id",id);
        map.put("chatBack",chatBack);

        try{

            return Result.success(map);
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


    @DeleteMapping("/deleteStory")
    public Result deleteStory(@RequestParam int id){
        try{
            recordService.deleteStory(id);
            return Result.success();
        }catch (Exception e){
            return Result.error();
        }
    }
}
