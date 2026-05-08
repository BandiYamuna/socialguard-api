package com.yamuna.socialguard.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.yamuna.socialguard.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

}