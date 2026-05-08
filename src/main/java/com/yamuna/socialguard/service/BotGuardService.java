package com.yamuna.socialguard.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class BotGuardService {

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    public boolean allowBotReply(Long postId) {

        Long count = redisTemplate.opsForValue()
                .increment(
                        "post:" + postId + ":bot_count"
                );

        return count <= 100;
    }
}