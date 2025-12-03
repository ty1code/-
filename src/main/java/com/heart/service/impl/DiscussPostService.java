package com.heart.service.impl;

import com.heart.domain.DiscussPost;
import com.heart.mapper.DiscussMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DiscussPostService {
    @Autowired
    private DiscussMapper discussMapper;

    public List<DiscussPost> findDiscussPosts() {
        List<DiscussPost> forums = discussMapper.getDiscuss();
        return forums;
    }

    public void addDiscussPost(DiscussPost post) {
        discussMapper.saveDiscuss(post);
    }

    public DiscussPost findDiscussPostById(int id) {
        return discussMapper.selectDiscussPosts(id);
    }

    public void updateCommentCount(int entityId, int count) {
        discussMapper.updateCommentCount(entityId, count);
    }
}
