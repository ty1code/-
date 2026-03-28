package com.heart.controller;

import com.heart.domain.Comment;
import com.heart.domain.DiscussPost;
import com.heart.domain.User;
import com.heart.dto.CommentWithReplyDTO;
import com.heart.dto.DiscussPostDetailDTO;
import com.heart.dto.PageInfoDTO;
import com.heart.dto.ReplyDTO;
import com.heart.service.impl.CommentService;
import com.heart.service.impl.DiscussPostService;
import com.heart.service.impl.LikeService;
import com.heart.service.impl.UserService;
import com.heart.util.Result;
import com.heart.util.UserThread;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@Slf4j
@CrossOrigin
public class DiscussPostController {
    @Autowired
    private DiscussPostService discussPostService;

    @Autowired
    private UserThread userThread;

    @Autowired
    private UserService userService;

    @Autowired
    private CommentService commentService;

    @Autowired
    private LikeService likeService;

    //获取所有帖子
    @GetMapping("/list")
    public Result<List<Map<String,Object>>> getList(){


        List<DiscussPost> list = discussPostService.findDiscussPosts();
        List<Map<String, Object>> discussPosts=new ArrayList<>();
        if(list!=null){
            for (DiscussPost post:list) {
                Map<String,Object>map=new HashMap<>();
                map.put("post",post);
                User user= userService.findUserById(post.getUserId());
                map.put("user",user);
                discussPosts.add(map);
            }
        }

        return Result.success(discussPosts);
    }

    //发帖子
    @PostMapping("/addDiscussPost")
    public Result addDiscussPost(@RequestBody DiscussPost discussPost) {
        User user = userThread.getUser();
        if (user == null) {
            return Result.error("你还没有登录哦!");
        }

        try {
            // 创建新的帖子对象，避免直接使用客户端传递的对象
            DiscussPost post = new DiscussPost();
            post.setUserId(user.getId());
            post.setTitle(discussPost.getTitle());
            post.setContent(discussPost.getContent());
            post.setCreateTime(discussPost.getCreateTime());
            post.setMood(discussPost.getMood());
            discussPostService.addDiscussPost(post);
            return Result.success();
        }catch (Exception e){
            return Result.error();
        }
    }

    // 帖子点进去后的详情
/*    @RequestMapping(path = "/detail/{discussPostId}", method = RequestMethod.GET)
    public String getDiscussPost(@PathVariable("discussPostId") int discussPostId, Model model, Page page) {
        // 帖子
        DiscussPost post = discussPostService.findDiscussPostById(discussPostId);
        model.addAttribute("post", post);
        // 作者
        User user = userService.findUserById(post.getUserId());
        model.addAttribute("user", user);
        // 点赞数量
        long likeCount = likeService.findEntityLikeCount(ENTITY_TYPE_POST, discussPostId);
        model.addAttribute("likeCount", likeCount);
        // 点赞状态
        int likeStatus = hostHolder.getUser() == null ? 0 :
                likeService.findEntityLikeStatus(hostHolder.getUser().getId(), ENTITY_TYPE_POST, discussPostId);
        model.addAttribute("likeStatus", likeStatus);

        // 评论分页信息
        page.setLimit(5);
        page.setPath("/discuss/detail/" + discussPostId);
        page.setRows(post.getCommentCount());

        // 评论: 给帖子的评论
        // 回复: 给评论的评论
        // 评论列表
        List<Comment> commentList = commentService.findCommentsByEntity(
                ENTITY_TYPE_POST, post.getId(), page.getOffset(), page.getLimit());
        // 评论VO列表
        List<Map<String, Object>> commentVoList = new ArrayList<>();
        if (commentList != null) {
            for (Comment comment : commentList) {
                // 评论VO
                Map<String, Object> commentVo = new HashMap<>();
                // 评论
                commentVo.put("comment", comment);
                // 作者
                commentVo.put("user", userService.findUserById(comment.getUserId()));
                // 点赞数量
                likeCount = likeService.findEntityLikeCount(ENTITY_TYPE_COMMENT, comment.getId());
                commentVo.put("likeCount", likeCount);
                // 点赞状态
                likeStatus = hostHolder.getUser() == null ? 0 :
                        likeService.findEntityLikeStatus(hostHolder.getUser().getId(), ENTITY_TYPE_COMMENT, comment.getId());
                commentVo.put("likeStatus", likeStatus);

                // 回复列表
                List<Comment> replyList = commentService.findCommentsByEntity(
                        ENTITY_TYPE_COMMENT, comment.getId(), 0, Integer.MAX_VALUE);
                // 回复VO列表
                List<Map<String, Object>> replyVoList = new ArrayList<>();
                if (replyList != null) {
                    for (Comment reply : replyList) {
                        Map<String, Object> replyVo = new HashMap<>();
                        // 回复
                        replyVo.put("reply", reply);
                        // 作者
                        replyVo.put("user", userService.findUserById(reply.getUserId()));
                        // 回复目标
                        User target = reply.getTargetId() == 0 ? null : userService.findUserById(reply.getTargetId());
                        replyVo.put("target", target);
                        // 点赞数量
                        likeCount = likeService.findEntityLikeCount(ENTITY_TYPE_COMMENT, reply.getId());
                        replyVo.put("likeCount", likeCount);
                        // 点赞状态
                        likeStatus = hostHolder.getUser() == null ? 0 :
                                likeService.findEntityLikeStatus(hostHolder.getUser().getId(), ENTITY_TYPE_COMMENT, reply.getId());
                        replyVo.put("likeStatus", likeStatus);

                        replyVoList.add(replyVo);
                    }
                }
                commentVo.put("replys", replyVoList);

                // 回复数量
                int replyCount = commentService.findCommentCount(ENTITY_TYPE_COMMENT, comment.getId());
                commentVo.put("replyCount", replyCount);

                commentVoList.add(commentVo);
            }
        }

        model.addAttribute("comments", commentVoList);

        return "/site/discuss-detail";
    }*/

    /**
     * 帖子详情API
     * @param discussPostId 帖子ID
     * @param currentPage 当前页码（前端传递，默认1）
     * @return 帖子详情DTO（JSON格式）
     */
    @GetMapping("/discuss/detail")
    public DiscussPostDetailDTO getDiscussPostDetail(
            @RequestParam int discussPostId,
            @RequestParam(defaultValue = "1") int currentPage) {

        // 1. 查询帖子基本信息
        DiscussPost post = discussPostService.findDiscussPostById(discussPostId);

        if (post == null) {
            // 可根据业务需求抛出异常或返回空DTO，这里简化处理
            return new DiscussPostDetailDTO();
        }

        // 2. 构建帖子详情DTO（核心：将post、user等数据映射到DTO）
        DiscussPostDetailDTO postDetailDTO = new DiscussPostDetailDTO();
        // 帖子基本信息映射
        postDetailDTO.setId(post.getId());
        postDetailDTO.setUserId(post.getUserId());
        postDetailDTO.setTitle(post.getTitle());
        postDetailDTO.setContent(post.getContent());
        postDetailDTO.setCreateTime(post.getCreateTime());
        postDetailDTO.setCommentCount(post.getCommentCount());
        postDetailDTO.setMood(post.getMood());

        // 3. 填充作者信息（只传前端需要的字段，避免敏感数据泄露）
        User author = userService.findUserById(post.getUserId());
        if (author != null) {
            postDetailDTO.setAuthorUsername(author.getName());
            postDetailDTO.setAuthorAvatarUrl(author.getHeaderUrl()); // 假设User有头像字段
        }

        // 4. 填充点赞信息
        long likeCount = likeService.findEntityLikeCount(ENTITY_TYPE_POST, discussPostId);
        int likeStatus = userThread.getUser() == null ? 0 :
                likeService.findEntityLikeStatus(userThread.getUser().getId(), ENTITY_TYPE_POST, discussPostId);
        postDetailDTO.setLikeCount(likeCount);
        postDetailDTO.setLikeStatus(likeStatus);

        // 5. 处理评论分页
        int pageSize = 5; // 每页显示5条评论（和原代码一致）
        int offset = (currentPage - 1) * pageSize; // 计算分页偏移量
        String path = "/discuss/detail/" + discussPostId; // 分页请求路径

        // 构建分页信息DTO
        PageInfoDTO pageInfoDTO = new PageInfoDTO();
        pageInfoDTO.setCurrentPage(currentPage);
        pageInfoDTO.setPageSize(pageSize);
        pageInfoDTO.setTotalPages((int) Math.ceil((double) post.getCommentCount() / pageSize));
        pageInfoDTO.setPath(path);
        postDetailDTO.setPageInfo(pageInfoDTO);

        // 6. 查询评论列表并转换为CommentWithReplyDTO
        List<Comment> commentList = commentService.findCommentsByEntity(
                ENTITY_TYPE_POST, post.getId(), offset, pageSize);
        List<CommentWithReplyDTO> commentWithReplyDTOList = new ArrayList<>();

        if (commentList != null && !commentList.isEmpty()) {
            for (Comment comment : commentList) {
                CommentWithReplyDTO commentDTO = new CommentWithReplyDTO();
                // 评论基本信息映射
                commentDTO.setId(comment.getId());
                commentDTO.setUserId(comment.getUserId());
                commentDTO.setEntityType(comment.getEntityType());//评论的类型 1-帖子 2-评论
                commentDTO.setEntityId(comment.getEntityId());//评论的帖子id
                commentDTO.setTargetId(comment.getTargetuserId());//评论的目标用户id
                commentDTO.setContent(comment.getContent());
                commentDTO.setCreateTime(comment.getCreateTime());
                //commentDTO.setStatus(comment.getStatus());

                // 评论作者信息
                User commentAuthor = userService.findUserById(comment.getUserId());
                if (commentAuthor != null) {
                    commentDTO.setAuthorUsername(commentAuthor.getName());
                    commentDTO.setAuthorAvatarUrl(commentAuthor.getHeaderUrl());
                }

                // 评论点赞信息
                long commentLikeCount = likeService.findEntityLikeCount(ENTITY_TYPE_COMMENT, comment.getId());
                int commentLikeStatus = userThread.getUser() == null ? 0 :
                        likeService.findEntityLikeStatus(userThread.getUser().getId(), ENTITY_TYPE_COMMENT, comment.getId());
                commentDTO.setLikeCount(commentLikeCount);
                commentDTO.setLikeStatus(commentLikeStatus);

                // 7. 查询回复列表并转换为ReplyDTO
                List<Comment> replyList = commentService.findCommentsByEntity(
                        ENTITY_TYPE_COMMENT, comment.getId(), 0, Integer.MAX_VALUE);
                List<ReplyDTO> replyDTOList = new ArrayList<>();

                if (replyList != null && !replyList.isEmpty()) {
                    for (Comment reply : replyList) {
                        ReplyDTO replyDTO = new ReplyDTO();
                        // 回复基本信息映射
                        replyDTO.setId(reply.getId());
                        replyDTO.setUserId(reply.getUserId());
                        replyDTO.setEntityType(reply.getEntityType());
                        replyDTO.setEntityId(reply.getEntityId());
                        replyDTO.setTargetId(reply.getTargetuserId());
                        replyDTO.setContent(reply.getContent());
                        replyDTO.setCreateTime(reply.getCreateTime());
                        //replyDTO.setStatus(reply.getStatus());

                        // 回复作者信息
                        User replyAuthor = userService.findUserById(reply.getUserId());
                        if (replyAuthor != null) {
                            replyDTO.setAuthorUsername(replyAuthor.getName());
                            replyDTO.setAuthorAvatarUrl(replyAuthor.getHeaderUrl());
                        }

                        // 被回复人信息（如果有targetId）
                        if (reply.getTargetuserId() != 0) {
                            User targetUser = userService.findUserById(reply.getTargetuserId());
                            if (targetUser != null) {
                                replyDTO.setTargetUsername(targetUser.getName());
                            }
                        }

                        // 回复点赞信息
                        long replyLikeCount = likeService.findEntityLikeCount(ENTITY_TYPE_COMMENT, reply.getId());
                        int replyLikeStatus = userThread.getUser() == null ? 0 :
                                likeService.findEntityLikeStatus(userThread.getUser().getId(), ENTITY_TYPE_COMMENT, reply.getId());
                        replyDTO.setLikeCount(replyLikeCount);
                        replyDTO.setLikeStatus(replyLikeStatus);

                        replyDTOList.add(replyDTO);
                    }
                }

                // 填充回复相关信息到评论DTO
                commentDTO.setReplys(replyDTOList);
                commentDTO.setReplyCount(commentService.findCommentCount(ENTITY_TYPE_COMMENT, comment.getId()));

                commentWithReplyDTOList.add(commentDTO);
            }
        }

        // 8. 将评论列表设置到帖子详情DTO
        postDetailDTO.setComments(commentWithReplyDTOList);

        // 返回DTO（自动转为JSON）
        return postDetailDTO;
    }

    // 常量：和原代码一致（建议抽到公共类中）
    private static final int ENTITY_TYPE_POST = 1;
    private static final int ENTITY_TYPE_COMMENT = 2;

}
