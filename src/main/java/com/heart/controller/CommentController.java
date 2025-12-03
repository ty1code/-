package com.heart.controller;

import com.heart.domain.Comment;
import com.heart.domain.DiscussPost;
import com.heart.domain.Event;
import com.heart.event.EventProducer;
import com.heart.service.impl.CommentService;
import com.heart.service.impl.DiscussPostService;
import com.heart.util.CommunityConstant;
import com.heart.util.Result;
import com.heart.util.UserThread;

import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.Date;

@RestController
@CrossOrigin
public class CommentController implements CommunityConstant {


    @Autowired
    private CommentService commentService;

    @Autowired
    private UserThread userThread;

    @Autowired
    private EventProducer eventProducer;

    @Autowired
    private DiscussPostService discussPostService;

    @Autowired
    private RedisTemplate redisTemplate;

    //发评论
    //@RequestMapping(path = "/add/{discussPostId}", method = RequestMethod.POST)
    @PostMapping("/addComment")
    public Result addComment(@RequestParam int discussPostId, @RequestBody Comment comment) {
        comment.setUserId(userThread.getUser().getId());
        comment.setEntityId(discussPostId);
        comment.setEntityType(ENTITY_TYPE_POST);//只能对帖子评论，还没有对评论的评论
        comment.setTargetuserId(comment.getTargetuserId());



        //comment.setCreateTime(new Date());
        commentService.addComment(comment);
//
//
//        //事件部分则是围绕这个动作展开的 "周边功能"，让系统功能更完善、用户体验更好。
//        // 触发评论事件（仅处理对帖子的评论）
//        Event event = new Event()
//                .setTopic(TOPIC_COMMENT)
//                .setUserId(userThread.getUser().getId())
//                //.setEntityType(comment.getEntityType())
//                //.setEntityId(comment.getEntityId())
//                .setData("postId", discussPostId);
//        // 只处理对帖子的评论
//        System.out.println("用户ID"+comment.getUserId());
//            DiscussPost target = discussPostService.findDiscussPostById(comment.getUserId());
//            event.setEntityUserId(target.getUserId());
//            eventProducer.fireEvent(event);  // 只有对帖子的评论才发布事件

        return Result.success("发布成功");
    }

}
