package com.heart.controller;

import com.heart.mapper.SoundTreeMapper;
import com.heart.util.JwtUtls;
import com.heart.util.Result;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;

@RestController
@CrossOrigin
@Slf4j
public class SoundTreeController {

    @Autowired
    SoundTreeMapper soundTreeMapper;

    //上传声音
    @PostMapping("/saveSound")
    public Result intoSound(HttpServletRequest req, MultipartFile file){

        String jwt= req.getHeader("token");
        Claims claims= JwtUtls.parseJWT(jwt);

        int id= (int) claims.get("userid");
        String id_str= claims.get("userid").toString();//Integer类型转String要用toString()
        System.out.println("用户id:"+id_str);
        //String filePath="/root/heartau/soundTree/user"+id_str;//声音路径
        String filePath="D:\\zhuomian\\heart\\upsound\\user"+id_str+".mp3";//声音路径

        try{
            //file.transferTo(new File("/usr/share/nginx/html/"+"user.jpg"));
            file.transferTo(new File(filePath));//将当前文件（file）转移 / 复制到指定路径的目标文件中。
            soundTreeMapper.intoSoundTree(filePath,id);
            System.out.println(filePath);
            return Result.success();
        }catch (Exception e){
            return Result.error("MP3路径存入错误");
        }
    }

    //获取声音
//    @GetMapping("/getSound")
//    public Result getSound(HttpServletRequest req){
//        String jwt= req.getHeader("token");
//        Claims claims= JwtUtls.parseJWT(jwt);
//
//        int id= (int) claims.get("userid");
//        String id_str= claims.get("userid").toString();//Integer类型转String要用toString()
//        System.out.println("用户id:"+id_str);
//        String filePath="/root/heartau/soundTree/user"+id_str;//声音路径
//        try{
//            String sound=soundTreeMapper.getSound(id);
//            return Result.success(sound);
//        }catch (Exception e){
//            return Result.error("获取MP3路径错误");
//        }
//    }
}
