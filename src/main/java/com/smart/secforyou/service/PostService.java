package com.smart.secforyou.service;

import com.smart.secforyou.model.PostLikesCount;
import com.google.cloud.firestore.CollectionReference;
import com.google.cloud.firestore.DocumentReference;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;

@Service
public class PostService {

    private final Firestore firestore;

    public PostService(Firestore firestore) {
        this.firestore = firestore;
    }

    public List<PostLikesCount> getPostLikesCount() throws InterruptedException, ExecutionException {
        List<PostLikesCount> postLikesCounts = new ArrayList<>();

        CollectionReference postsCollection = firestore.collection("posts");
        QuerySnapshot postsSnapshot = postsCollection.get().get();

        for (QueryDocumentSnapshot postDocument : postsSnapshot.getDocuments()) {
            String postId = postDocument.getId();
            CollectionReference likedByCollection = postDocument.getReference().collection("likedBy");
            QuerySnapshot likedBySnapshot = likedByCollection.get().get();
            int likesCount = likedBySnapshot.size();

            postLikesCounts.add(new PostLikesCount(postId, likesCount));
        }

        return postLikesCounts;
    }

    public long getTotalLikesCount() throws InterruptedException, ExecutionException {
        long totalLikes = 0;

        CollectionReference postsCollection = firestore.collection("posts");
        QuerySnapshot postsSnapshot = postsCollection.get().get();

        for (QueryDocumentSnapshot postDocument : postsSnapshot.getDocuments()) {
            CollectionReference likedByCollection = postDocument.getReference().collection("likedBy");
            QuerySnapshot likedBySnapshot = likedByCollection.get().get();
            totalLikes += likedBySnapshot.size();
        }

        return totalLikes;
    }

    public List<String> getUserLikedPosts(String userId) throws InterruptedException, ExecutionException {
        List<String> userLikedPostIds = new ArrayList<>();

        CollectionReference postsCollection = firestore.collection("posts");
        QuerySnapshot postsSnapshot = postsCollection.get().get();

        for (QueryDocumentSnapshot postDocument : postsSnapshot.getDocuments()) {
            String postId = postDocument.getId();
            CollectionReference likedByCollection = postDocument.getReference().collection("likedBy");

            if (likedByCollection.document(userId).get().get().exists()) {
                userLikedPostIds.add(postId);
            }
        }

        return userLikedPostIds;
    }

    public List<String> getUsersWhoLikedPost(String postId) throws InterruptedException, ExecutionException {
        List<String> userIds = new ArrayList<>();

        DocumentReference postDocRef = firestore.collection("posts").document(postId);
        CollectionReference likedByCollection = postDocRef.collection("likedBy");

        QuerySnapshot likedBySnapshot = likedByCollection.get().get();
        for (QueryDocumentSnapshot userDoc : likedBySnapshot.getDocuments()) {
            userIds.add(userDoc.getId());
        }

        return userIds;
    }
}