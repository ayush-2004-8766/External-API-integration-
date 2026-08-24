package com.example.ExternalApiIntegration.controller;
import com.example.ExternalApiIntegration.dto.ComentDto;
import com.example.ExternalApiIntegration.service.CommentService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class CommentController {

    private final CommentService commentService;

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @GetMapping("/comments")
    public ComentDto[] getComments() {


        return commentService.getComments();
    }
}
