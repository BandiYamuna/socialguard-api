package com.yamuna.socialguard.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.yamuna.socialguard.entity.Bot;

public interface BotRepository extends JpaRepository<Bot, Long> {

}