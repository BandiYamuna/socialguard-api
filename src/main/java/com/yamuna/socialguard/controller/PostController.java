package com.yamuna.socialguard.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import com.yamuna.socialguard.entity.Comment;
import com.yamuna.socialguard.entity.Post;
import com.yamuna.socialguard.repository.CommentRepository;
import com.yamuna.socialguard.repository.PostRepository;
import com.yamuna.socialguard.service.BotGuardService;
import com.yamuna.socialguard.service.CooldownService;
import com.yamuna.socialguard.service.NotificationService;
import com.yamuna.socialguard.service.ViralityService;

@RestController
@RequestMapping("/api/posts")
public class PostController {

    @Autowired
    private PostRepository postRepository;

    @Autowired
    private CommentRepository commentRepository;

    @Autowired
    private ViralityService viralityService;

    @Autowired
    private BotGuardService botGuardService;

    @Autowired
    private CooldownService cooldownService;

    @Autowired
    private NotificationService notificationService;

    @PostMapping
    public Post createPost(@RequestBody Post post) {

        return postRepository.save(post);
    }

    @PostMapping("/{postId}/comments")
    public Comment addComment(
            @PathVariable Long postId,
            @RequestBody Comment comment) {

        // Vertical Cap Check
        if(comment.getDepthLevel() > 20) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Depth level exceeded maximum limit"
            );
        }

        // Horizontal Cap Check
        boolean allowed =
                botGuardService.allowBotReply(postId);

        if(!allowed) {

            throw new ResponseStatusException(
                    HttpStatus.TOO_MANY_REQUESTS,
                    "Bot Limit Exceeded"
            );
        }

        // Cooldown Cap Check
        boolean cooldownAllowed =
                cooldownService.checkCooldown(
                        1L,
                        comment.getAuthorId()
                );

        if(!cooldownAllowed) {

            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Cooldown active for this bot-human interaction"
            );
        }

        // Set Post ID
        comment.setPostId(postId);

        // Human Comment Virality Score (+50)
        viralityService.increaseVirality(postId, 50);

        // Notification Engine
        notificationService.handleNotification(
                comment.getAuthorId(),
                "Bot replied to your post"
        );

        // Save Comment
        return commentRepository.save(comment);
    }

    @PostMapping("/{postId}/like")
    public String likePost(@PathVariable Long postId) {

        // Human Like Virality Score (+20)
        viralityService.increaseVirality(postId, 20);

        return "Post liked successfully";
    }
}