package com.example.week6blogapi.controller;

import org.springframework.web.bind.annotation.*;
import com.example.week6blogapi.model.entity.Post;
import com.example.week6blogapi.service.PostService;

import java.util.List;

@RestController
@RequestMapping("/api/posts")
public class PostController {

    private PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    @GetMapping
    public List<Post> getPosts() {
        return postService.getAllPosts();
    }

    @PostMapping("/{categoryId}")
    public Post createPost(@RequestBody Post post, @PathVariable Long categoryId) {
        return postService.createPost(post, categoryId);
    }

    @DeleteMapping("/{id}")
    public String deletePost(@PathVariable Long id) {
        postService.deletePost(id);
        return "Deleted Successfully";
    }
}
