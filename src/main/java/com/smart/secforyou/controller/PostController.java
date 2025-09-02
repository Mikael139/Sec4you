package com.smart.secforyou.controller;

import com.smart.secforyou.model.PostLikesCount;
import com.smart.secforyou.service.PostService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.concurrent.ExecutionException;

@RestController
@RequestMapping("/api/v1/posts")
public class PostController {

    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    @GetMapping("/likes")
    public List<PostLikesCount> getPostsLikes() throws InterruptedException, ExecutionException {
        return postService.getPostLikesCount();
    }

    @GetMapping("/total-likes")
    public long getTotalLikes() throws InterruptedException, ExecutionException {
        return postService.getTotalLikesCount();
    }

    @GetMapping("/likes/{userId}")
    public List<String> getUserLikedPosts(@PathVariable String userId) throws InterruptedException, ExecutionException {
        return postService.getUserLikedPosts(userId);
    }

    @GetMapping("/{postId}/liked-by")
    public List<String> getUsersWhoLikedPost(@PathVariable String postId) throws InterruptedException, ExecutionException {
        return postService.getUsersWhoLikedPost(postId);
    }
}