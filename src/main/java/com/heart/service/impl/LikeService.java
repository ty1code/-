package com.heart.service.impl;

import com.heart.mapper.SoundTreeMapper;
import com.heart.util.RedisKeyUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.data.redis.core.RedisOperations;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.SessionCallback;
import org.springframework.stereotype.Service;

@Service
public class LikeService {

    @Autowired
    private RedisTemplate redisTemplate;

    //点赞
    public void like(int userId, int entityType, int entityId, int entityUserId) {
        redisTemplate.execute(new SessionCallback() {
            @Override
            public Object execute(RedisOperations operations) throws DataAccessException {
                String entityLikeKey = RedisKeyUtil.getEntityLikeKey(entityType, entityId);
                System.out.println("entityLikeKey::"+entityLikeKey);
                String userLikeKey = RedisKeyUtil.getUserLikeKey(entityUserId);
                System.out.println("userLikeKey::"+userLikeKey);

                // 判断当前用户是否已经点赞该实体
                boolean isMember = operations.opsForSet().isMember(entityLikeKey, userId);

                operations.multi();

                if (isMember) {
                    // 如果已点赞，则取消点赞：
                    // 从实体的点赞集合中移除当前用户ID
                    operations.opsForSet().remove(entityLikeKey, userId);//Set
                    // 减少被点赞用户的获赞数量
                    operations.opsForValue().decrement(userLikeKey);
                } else {
                    // 如果未点赞，则执行点赞：
                    // 将当前用户ID添加到实体的点赞集合中
                    operations.opsForSet().add(entityLikeKey, userId);//Set
                    // 增加被点赞用户的获赞数量
                    operations.opsForValue().increment(userLikeKey);//String
                }

                return operations.exec();
            }
        });
    }

    // 查询某实体点赞的数量
    public long findEntityLikeCount(int entityType, int entityId) {
        String entityLikeKey = RedisKeyUtil.getEntityLikeKey(entityType, entityId);
        return redisTemplate.opsForSet().size(entityLikeKey);
    }

    // 查询某人对某实体的点赞状态
    public int findEntityLikeStatus(int userId, int entityType, int entityId) {
        String entityLikeKey = RedisKeyUtil.getEntityLikeKey(entityType, entityId);
        return redisTemplate.opsForSet().isMember(entityLikeKey, userId) ? 1 : 0;
    }

    // 查询某个用户获得的赞
    public int findUserLikeCount(int userId) {
        String userLikeKey = RedisKeyUtil.getUserLikeKey(userId);
        Integer count = (Integer) redisTemplate.opsForValue().get(userLikeKey);
        return count == null ? 0 : count.intValue();
    }

}
