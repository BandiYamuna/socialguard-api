package com.yamuna.socialguard.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.yamuna.socialguard.entity.Comment;

public interface CommentRepository extends JpaRepository<Comment, Long> {

}