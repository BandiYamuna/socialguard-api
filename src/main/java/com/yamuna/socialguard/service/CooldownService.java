package com.yamuna.socialguard.service;

import java.util.concurrent.TimeUnit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class CooldownService {

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    public boolean checkCooldown(Long botId,
                                 Long humanId) {

        String key =
                "cooldown:bot_" + botId +
                ":human_" + humanId;

        Boolean exists =
                redisTemplate.hasKey(key);

        if(Boolean.TRUE.equals(exists)) {

            return false;
        }

        redisTemplate.opsForValue().set(
                key,
                "active",
                10,
                TimeUnit.MINUTES
        );

        return true;
    }
}