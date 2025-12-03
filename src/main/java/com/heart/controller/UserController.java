package com.heart.controller;

import com.heart.domain.FeedBack;
import com.heart.domain.User;
import com.heart.mapper.UserMapper;
import com.heart.service.impl.LikeService;
import com.heart.service.impl.SoundTreeImpl;
import com.heart.service.impl.UserService;
import com.heart.util.JwtUtls;
import com.heart.util.Result;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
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

    @Autowired
    SoundTreeImpl soundTreeImpl;

    @Autowired
    LikeService likeService;

//    @Autowired
//    HttpServletRequest req;

    //登录
    @PostMapping("/login")
    public Result login(@RequestParam String name, @RequestParam String password) throws IOException {
        User user = userMapper.login(name);
        if(userService.login(name, password)){
            Map<String,Object> claims=new HashMap<>();
            claims.put("name",name);
            //claims.put("password",password);
            //System.out.println("userController用户id"+userMapper.getId(name));检查用户id是否成功存入
            claims.put("userid",userMapper.getId(name));//把用户ID加进去

            String jwt = JwtUtls.generateJwt(claims);
            log.info("登录后的jwt：{}",jwt);

            //创建用户个人声音树洞文件
            soundTreeImpl.createUserDir(userMapper.getId(name));

            return Result.success(jwt);
        } else
            return Result.error("500","输入错误，请重新输入");
    }

    //注册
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

    //修改密码
    @PostMapping("/password")
    public Result password(@RequestParam String name, @RequestParam String password,HttpServletRequest req){
        String jwt = req.getHeader("token");
        Claims claims = JwtUtls.parseJWT(jwt);
        int userId=(int)claims.get("userid");
        if(userService.password(name,password,userId)){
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
        //user.setId((int)claims.get("userid"));
        try{
            userService.clearCache((int)claims.get("userid"));
            log.info("id为后面数字的用户信息变更，清理缓存：{}",user.getId());
            int num=userMapper.personal(user);
            if(num==1){
                return Result.success();
            }else return Result.error("修改失败");
        }catch (Exception e){
            return Result.error("服务异常");
        }
    }

    //获取个人信息
    @GetMapping("/getper")
    public Result getPer(HttpServletRequest req){

        String jwt = req.getHeader("token");
        Claims claims = JwtUtls.parseJWT(jwt);
        try{

            int id=(int)claims.get("userid");
            List<User> list=userMapper.getPersonal(id);

            int likeCount = likeService.findUserLikeCount(id);
            System.out.println("点赞数量"+likeCount);


            if (list != null && !list.isEmpty()) {
                User user = list.get(0);
                String originalUrl = user.getHeaderUrl();

                // 生成随机数（可以是时间戳或随机整数）
                long randomValue = System.currentTimeMillis(); // 使用当前时间戳作为随机值
                // 或者使用随机整数: int randomValue = new Random().nextInt(1000000);

                if(originalUrl!=null){
                    // 拼接随机参数
                    String urlWithRandom;
                    if (originalUrl.contains("?")) {
                        // 如果已有参数，用&连接
                        urlWithRandom = originalUrl + "&random=" + randomValue;
                    } else {
                        // 如果没有参数，用?连接
                        urlWithRandom = originalUrl + "?random=" + randomValue;
                    }
                    // 更新用户对象中的headerUrl
                    user.setHeaderUrl(urlWithRandom);
                }



                user.setLikeCount(likeCount);  // 赋值获赞数
            }

            System.out.println(list);
            return Result.success(list);
        }catch (Exception e){
            log.info("getper:",e);
            //System.out.println(e);
            return Result.error("服务异常");
        }
    }

    //提交反馈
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
