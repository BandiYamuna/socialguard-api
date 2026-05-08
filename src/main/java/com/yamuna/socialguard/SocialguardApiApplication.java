package com.yamuna.socialguard;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class SocialguardApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(SocialguardApiApplication.class, args);
    }
}