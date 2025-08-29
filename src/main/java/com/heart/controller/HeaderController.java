package com.heart.controller;

import com.heart.domain.User;
import com.heart.mapper.UserMapper;
import com.heart.util.JwtUtls;
import com.heart.util.Result;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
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

//    @Autowired
//    HttpServletRequest req;

    @PostMapping("/upload")
    //@ResponseBody
    public Result upload(MultipartFile file,HttpServletRequest req) throws IOException {

        //String originalFilename = file.getOriginalFilename();//用file对象中的原始对象名
        String jwt= req.getHeader("token");
        Claims claims=JwtUtls.parseJWT(jwt);

        String id= claims.get("userid").toString();//Integer类型转String要用toString()
        System.out.println("用户id:"+id);
        String URL="http://47.108.52.221:8085/user"+id+".jpg";//直接存URL

        String filePath="/usr/share/nginx/header/user"+id+".jpg";
        //String filePath="D:\\zhuomian\\upload\\user"+id+".jpg";

        try{
            //file.transferTo(new File("/usr/share/nginx/html/"+"user.jpg"));
            file.transferTo(new File(filePath));//将当前文件（file）转移 / 复制到指定路径的目标文件中。
            userMapper.header(URL,id);
            System.out.println(filePath);
            return Result.success(URL);
        }catch (Exception e){
            return Result.error("图片传输错误");
        }
    }


    @GetMapping("/getHeader")
    public Result getHeader(HttpServletRequest req){
        String jwt= req.getHeader("token");
        Claims claims=JwtUtls.parseJWT(jwt);

        try{
            User headerUrl=userMapper.gerHeader((int)claims.get("userid"));
            return Result.success(headerUrl);
        }catch (Exception e){
            return Result.error();
        }
    }




}
