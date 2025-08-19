package com.heart.controller;

import com.heart.mapper.UserMapper;
import com.heart.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

@CrossOrigin
@RestController
public class HeaderController {

    @Autowired
    UserMapper userMapper;

    @PostMapping("/upload")
    //@ResponseBody
    public Result upload(MultipartFile file,String id) throws IOException {
        //String originalFilename = file.getOriginalFilename();//用file对象中的原始对象名
        System.out.println("用户id:"+id);
        //String filePath="/usr/share/nginx/header/user"+id+".jpg";
        String filePath="D:\\zhuomian\\upload\\user"+id+".jpg";

        try{
            //file.transferTo(new File("/usr/share/nginx/html/"+"user.jpg"));
            file.transferTo(new File(filePath));
            userMapper.header(filePath,id);
            System.out.println(filePath);
            return Result.success();
        }catch (Exception e){
            return Result.error("图片传输错误");
        }
    }






}
