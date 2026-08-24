package com.example.ExternalApiIntegration.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ComentDto {
    private int postId;
    private int id;
    private String name;
    private String email;
    private String body;
}

