package com.yamuna.socialguard.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.yamuna.socialguard.entity.Post;

public interface PostRepository extends JpaRepository<Post, Long> {

}