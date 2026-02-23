package com.postapp.postapp.controller;

import com.postapp.postapp.model.Post;
import com.postapp.postapp.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/posts")
public class PostController {

    @Autowired
    private PostService postService;

    // CREATE - POST http://localhost:8080/posts
    @PostMapping
    public Post createPost(@RequestBody Post post) {
        return postService.createPost(post);
    }

    // READ ALL - GET http://localhost:8080/posts
    @GetMapping
    public List<Post> getAllPosts() {
        return postService.getAllPosts();
    }

    // READ ONE - GET http://localhost:8080/posts/1
    @GetMapping("/{id}")
    public Post getPostById(@PathVariable int id) {
        return postService.getPostById(id)
                .orElseThrow(() -> new RuntimeException("Post not found!"));
    }

    // UPDATE - PUT http://localhost:8080/posts/1
    @PutMapping("/{id}")
    public Post updatePost(@PathVariable int id, @RequestBody Post post) {
        return postService.updatePost(id, post);
    }

    // DELETE - DELETE http://localhost:8080/posts/1
    @DeleteMapping("/{id}")
    public String deletePost(@PathVariable int id) {
        postService.deletePost(id);
        return "Post #" + id + " deleted!";
    }
}