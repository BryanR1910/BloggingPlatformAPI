package com.bryan.BloggingPlatformAPI.controller;

import com.bryan.BloggingPlatformAPI.model.Post;
import com.bryan.BloggingPlatformAPI.model.dto.RequestPostDto;
import com.bryan.BloggingPlatformAPI.model.dto.UpdatePostDto;
import com.bryan.BloggingPlatformAPI.service.PostService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/api")
public class PostController {
    private final PostService postService;

    public PostController(PostService postService){
        this.postService = postService;
    }

    @PostMapping("posts")
    public ResponseEntity<Post> addPost(@Valid @RequestBody RequestPostDto postDto){
        Post post = postService.addPost(postDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(post);
    }

    @PutMapping("posts/{id}")
    public ResponseEntity<Post> updatePost(@Valid @RequestBody UpdatePostDto postDto, @PathVariable("id") int id){
        Post post = postService.updatePost(postDto, id);
        return ResponseEntity.ok(post);
    }

    @DeleteMapping("posts/{id}")
    public ResponseEntity<Void> deletePost(@PathVariable("id") int id){
        postService.deletePost(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("posts/{id}")
    public ResponseEntity<Post> getPostById(@PathVariable("id") int id){
        Post post = postService.getPostById(id);
        return ResponseEntity.ok(post);
    }

    @GetMapping("posts")
    public ResponseEntity<List<Post>> getAllPosts(@RequestParam(required = false) String term){
        List<Post> posts;
        if(term == null || term.isBlank()){
            posts = postService.getAllPosts();
        } else {
            posts = postService.getPostsByTerm(term);
        }

        return ResponseEntity.ok(posts);
    }

}
