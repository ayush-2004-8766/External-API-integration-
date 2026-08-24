package com.example.ExternalApiIntegration.controller;
import com.example.ExternalApiIntegration.dto.PostDto;
import com.example.ExternalApiIntegration.service.PostService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class PostController {

    private final PostService postService;


    public PostController(PostService postService) {
        this.postService = postService;
    }


    @GetMapping("/posts")
    public PostDto[] getPosts() {

        return postService.getAllPosts();
    }
}
