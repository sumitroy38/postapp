package com.postapp.postapp.controller;

import com.postapp.postapp.model.Comment;
import com.postapp.postapp.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/posts/{postId}/comments")
public class CommentController {

    @Autowired
    private CommentService commentService;

    // ADD comment to a post - POST http://localhost:8080/posts/1/comments
    @PostMapping
    public Comment addComment(@PathVariable int postId, @RequestBody Comment comment) {
        comment.setPostId(postId);
        return commentService.addComment(comment);
    }

    // GET all comments for a post - GET http://localhost:8080/posts/1/comments
    @GetMapping
    public List<Comment> getComments(@PathVariable int postId) {
        return commentService.getCommentsByPostId(postId);
    }

    // DELETE a comment - DELETE http://localhost:8080/posts/1/comments/3
    @DeleteMapping("/{commentId}")
    public String deleteComment(@PathVariable int commentId) {
        commentService.deleteComment(commentId);
        return "Comment #" + commentId + " deleted!";
    }
}