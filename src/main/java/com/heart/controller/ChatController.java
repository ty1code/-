package com.heart.controller;

import com.heart.domain.ChatMsg;
import com.heart.domain.StoryRecord;
import com.heart.mapper.RecordMapper;
import com.heart.service.impl.DoubaoService;
//import com.heart.service.SoundService;
//import com.heart.service.UbSevice;
import com.heart.service.impl.XunfeiService;
import com.heart.util.JwtUtls;
import com.heart.util.KuoHao;
import com.heart.util.Result;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.web.bind.annotation.*;

import com.mysql.cj.jdbc.exceptions.MysqlDataTruncation;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;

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

    private List<String> result;




    @PostMapping("/chat")
    public Result chat(@RequestBody ChatMsg chatMsg, HttpServletRequest req) throws Exception {

        //获取token并解析，从中获取id
        String jwt = req.getHeader("token");
        Claims claims = JwtUtls.parseJWT(jwt);
        System.out.println("chatjwt："+claims);
        System.out.println("chattoken:"+jwt);
        System.out.println("jwt中获取的id："+claims.get("userid"));


//原始版本
        //把每段对话存起来
//        try{
//            recordMapper.chatRecord(chatMsg.getUserMessage(), null,LocalDateTime.now(),(Integer) claims.get("userid"));
//        }catch (Exception e){
//            return Result.error("系统繁忙，请稍后再试");
//        }
//        String chatBack =aiService.chatWithAI(chatMsg.getUserMessage());
//        recordMapper.chatRecord(null,chatBack,LocalDateTime.now(),(Integer) claims.get("userid"));
//        try{
//            xunfeiService.Tts(chatBack);
//            return Result.success(chatBack);
//        } catch (DataIntegrityViolationException e) {
//            // 7. 捕获“数据完整性异常”（最外层异常，包含字段过长）
//            // 判断是否是“字段过长”导致的异常
//            if (e.getCause() instanceof MysqlDataTruncation) {
//                MysqlDataTruncation truncationEx = (MysqlDataTruncation) e.getCause();
//                // 进一步确认是 chatBack 字段过长（可选，更精准）
//                if (truncationEx.getMessage().contains("chatBack")) {
//                    return Result.error("AI回复内容过长，暂时无法存储对话，请尝试简化提问");
//                }
//                // 若其他字段过长（如userMessage），返回通用提示
//                return Result.error("输入内容过长，请简化后重试");
//            }
//            // 其他数据完整性异常（如主键冲突），返回通用提示
//            return Result.error("数据存储异常，请稍后再试");
//
//        } catch (Exception e){
//            return Result.error(chatBack,"语音合成错误");
//        }


        String chatBack = null;
        try {
            // 2. 存储用户消息
            recordMapper.chatRecord(chatMsg.getUserMessage(), null, LocalDateTime.now(), (Integer) claims.get("userid"));

            // 3. 调用AI生成回复
            chatBack = aiService.chatWithAI(chatMsg.getUserMessage());
            if (chatBack == null || chatBack.trim().isEmpty()) {
                throw new RuntimeException("AI未返回有效内容");
            }

            // 4. 存储AI回复（这里会抛“字段过长”异常）
            recordMapper.chatRecord(null, chatBack, LocalDateTime.now(), (Integer) claims.get("userid"));

            // 5. 语音合成（合成失败不影响对话存储，单独catch）
            try {
                xunfeiService.Tts(chatBack);
            } catch (Exception e) {
                // 语音合成失败：返回AI文本，但提示合成错误
                return Result.error( "语音合成失败，文本回复：" + chatBack);
            }

            // 6. 所有成功：返回正常结果
            return Result.success(chatBack);

        } catch (DataIntegrityViolationException e) {
            // 7. 捕获“数据完整性异常”（最外层异常，包含字段过长）
            // 判断是否是“字段过长”导致的异常
            if (e.getCause() instanceof MysqlDataTruncation) {
                MysqlDataTruncation truncationEx = (MysqlDataTruncation) e.getCause();
                // 进一步确认是 chatBack 字段过长（可选，更精准）
                if (truncationEx.getMessage().contains("chatBack")) {
                    return Result.error( "AI回复内容过长，暂时无法存储对话，请尝试简化提问");
                }
                // 若其他字段过长（如userMessage），返回通用提示
                return Result.error( "输入内容过长，请简化后重试");
            }
            // 其他数据完整性异常（如主键冲突），返回通用提示
            return Result.error( "数据存储异常，请稍后再试");

        } catch (RuntimeException e) {
            // 8. 捕获AI返回空的异常
            return Result.error("500", e.getMessage());

        } catch (Exception e) {
            // 9. 捕获其他所有异常（如数据库连接超时）
            e.printStackTrace(); // 日志打印，方便排查问题
            return Result.error("500", "系统繁忙，请稍后再试");
        }


    }

    @PostMapping("/emo")
    public Result emo(@RequestBody ChatMsg chatMsg) throws Exception {
        //List<String> result=new ArrayList<>();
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
