package com.animesh.post.controller;

import com.animesh.post.dto.PostDto;
import com.animesh.post.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/users")
public class PostController {

    private PostService postService;

    @Autowired
    public PostController(PostService postService) {
        this.postService = postService;
    }

    @PostMapping("{id}/posts")
    ResponseEntity<PostDto> addPost(@PathVariable("id") Long userId,@RequestBody PostDto postDto){
        PostDto savedPostDto = postService.addPost(userId,postDto);
        return new ResponseEntity<>(savedPostDto, HttpStatus.CREATED);
    }

    @GetMapping("{id}/posts/{postId}")
    ResponseEntity<PostDto> getPostById(@PathVariable("id") Long userId ,@PathVariable Long postId){
        return ResponseEntity.ok(postService.getPostById(userId,postId));
    }

    @GetMapping("{id}/posts")
    ResponseEntity<List<PostDto>> getAllPostsByUserId(@PathVariable("id") Long userId){
        return ResponseEntity.ok(postService.getAllPostsByUserId(userId));
    }

    @PutMapping("{id}/posts/{postId}")
    ResponseEntity<PostDto> updatePost(@PathVariable("id") Long userId,@PathVariable Long postId,
                                       @RequestBody PostDto postDto){
        return ResponseEntity.ok(postService.updatePost(userId, postId, postDto));
    }

    @DeleteMapping("{id}/posts/{postId}")
    ResponseEntity<String> deletePost(@PathVariable("id") Long userId,@PathVariable Long postId)
    {
        postService.deletePost(userId, postId);
        return ResponseEntity.ok("Post deleted successfully");
    }
}
