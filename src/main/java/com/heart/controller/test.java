package com.heart.controller;


import com.heart.util.KuoHao;
import com.heart.util.Result;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin
public class test {

    //private static final Logger logger = LoggerFactory.getLogger(UbSevice.class);

    @GetMapping("/test")
    public Result ub() {
        List<String> result;
        result = KuoHao.extractTextInBrackets("看得出来你现在处于一种(兴奋、喜悦)的情绪中呢，真为你感到高兴呀！", false);
        System.out.println(result);
        return Result.success(result);
    }

    /**
     * 易魔声
     * @return
     */
//    @GetMapping("/sound")
//    public String sound(){
//        try{
//            ubSevice.sound("好好好");
//            return "sound ok";
//        }catch (Exception e){
//            logger.error("调用ubService.sound方法失败", e);
//            return "服务错误";
//        }
//
//
//    }
}
