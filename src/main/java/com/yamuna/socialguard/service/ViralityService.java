package com.yamuna.socialguard.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class ViralityService {

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    public Long increaseVirality(Long postId, int score) {

        return redisTemplate.opsForValue()
                .increment(
                        "post:" + postId + ":virality_score",
                        score
                );
    }
}