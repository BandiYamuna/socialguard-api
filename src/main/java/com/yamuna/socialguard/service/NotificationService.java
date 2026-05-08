package com.yamuna.socialguard.service;

import java.util.concurrent.TimeUnit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    public void handleNotification(Long userId,
                                   String message) {

        String cooldownKey =
                "notif:cooldown:user:" + userId;

        Boolean exists =
                redisTemplate.hasKey(cooldownKey);

        if(Boolean.TRUE.equals(exists)) {

            redisTemplate.opsForList().rightPush(
                    "user:" + userId +
                    ":pending_notifs",
                    message
            );

        } else {

            System.out.println(
                    "Push Notification Sent to User"
            );

            redisTemplate.opsForValue().set(
                    cooldownKey,
                    "active",
                    15,
                    TimeUnit.MINUTES
            );
        }
    }
}