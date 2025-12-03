package com.heart.service.impl;

import com.heart.domain.Comment;
import com.heart.mapper.CommentMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.util.HtmlUtils;

import java.util.List;

import static com.heart.util.CommunityConstant.ENTITY_TYPE_POST;

@Service
public class CommentService {

    @Autowired
    private CommentMapper commentMapper;

    @Autowired
    private DiscussPostService discussPostService;


    @Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
    public void addComment(Comment comment) {
        if (comment == null) {
            throw new IllegalArgumentException("参数不能为空!");
        }

        // 添加评论
        /**
         * 对评论内容进行 HTML 转义，防止 XSS（跨站脚本攻击）将 HTML 中的特殊字符转换为HTML 实体编码
         * （避免浏览器将其解析为实际的 HTML 标签）
         */
        comment.setContent(HtmlUtils.htmlEscape(comment.getContent()));
        //comment.setContent(sensitiveFilter.filter(comment.getContent()));//敏感词过滤
        commentMapper.insertComment(comment);

        // 更新帖子评论数量
        if (comment.getEntityType() == ENTITY_TYPE_POST) {
            int count = commentMapper.selectCountByEntity(comment.getEntityType(), comment.getEntityId());
            discussPostService.updateCommentCount(comment.getEntityId(), count);
        }
    }

    public List<Comment> findCommentsByEntity(int entityTypePost, int id, int offset, int pageSize) {
        return commentMapper.selectCommentsByEntity(entityTypePost, id, offset, pageSize);
    }

    public int findCommentCount(int entityTypeComment, int id) {
        return commentMapper.selectCommentCount(entityTypeComment, id);
    }
}
