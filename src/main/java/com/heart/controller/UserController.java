package com.heart.controller;

import com.heart.domain.FeedBack;
import com.heart.domain.User;
import com.heart.mapper.UserMapper;
import com.heart.service.impl.UserService;
import com.heart.util.JwtUtls;
import com.heart.util.Result;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.text.SimpleDateFormat;
import java.util.*;

@RestController
@CrossOrigin
@Slf4j
public class UserController {
    @Autowired
    UserMapper userMapper;

    @Autowired
    UserService userService;

//    @Autowired
//    HttpServletRequest req;

    @PostMapping("/login")
    public Result login(@RequestParam String name, @RequestParam String password){
        User user = userMapper.login(name);
        if(userService.login(name, password)){
            Map<String,Object> claims=new HashMap<>();
            claims.put("name",name);
            claims.put("password",password);
            //System.out.println("userController用户id"+userMapper.getId(name));检查用户id是否成功存入
            claims.put("userid",userMapper.getId(name));//把用户ID加进去
            String jwt = JwtUtls.generateJwt(claims);
            log.info("登录后的jwt：{}",jwt);
            return Result.success(jwt);
        } else
            return Result.error("500","输入错误，请重新输入");
    }

    @PostMapping("/register")
    public Result register(@RequestParam String name, @RequestParam String password, HttpServletResponse response){
        if(!userService.regNum(name)){
            return Result.error("501","用户名已存在","服务错误");
        }
        if(userMapper.register(name,password)==1){
            return Result.success("注册成功");
        }
        return Result.error("注册失败");
    }

    @PostMapping("/password")
    public Result password(@RequestParam String name, @RequestParam String password,HttpServletResponse response){
        if(userService.password(name, password)){
            return Result.success();
        }
        //response.setStatus(401);
        return Result.error("服务错误");
    }

    //修改个人信息
    @PutMapping("/personal")
    public Result personal(@RequestBody User user,HttpServletRequest req){

        String jwt = req.getHeader("token");
        Claims claims = JwtUtls.parseJWT(jwt);
        user.setId((int)claims.get("userid"));
        try{
            int num=userMapper.personal(user);
            if(num==1){
                return Result.success();
            }else return Result.error("修改失败");
        }catch (Exception e){
            return Result.error("服务异常");
        }
    }

    @GetMapping("/getper")
    public Result getPer(HttpServletRequest req){

        String jwt = req.getHeader("token");
        Claims claims = JwtUtls.parseJWT(jwt);
        try{

            int id=(int)claims.get("userid");
            List<User> list=userMapper.getPersonal(id);
                return Result.success(list);
        }catch (Exception e){
            return Result.error("服务异常");
        }
    }

    @PostMapping("/feedback")
    public Result feedback(@RequestBody FeedBack feedBack){
        log.info("提交的反馈信息：{}",feedBack);
        try{
            //feedBack.setDate(new Date());
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            String formattedDate = sdf.format(new Date());
            log.info("格式化后的日期：{}",formattedDate);
            feedBack.setDate(formattedDate);

            userMapper.feedback(feedBack);

            return Result.success();
        }catch (Exception e){
            return Result.error("服务错误");
        }
    }
}
