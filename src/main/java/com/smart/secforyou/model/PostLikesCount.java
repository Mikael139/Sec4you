package com.smart.secforyou.model;

public class PostLikesCount {
    private String postId;
    private int likesCount;

    public PostLikesCount(String postId, int likesCount) {
        this.postId = postId;
        this.likesCount = likesCount;
    }

    public String getPostId() {
        return postId;
    }

    public int getLikesCount() {
        return likesCount;
    }
}
