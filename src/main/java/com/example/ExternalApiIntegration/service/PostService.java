package com.example.ExternalApiIntegration.service;

import com.example.ExternalApiIntegration.dto.PostDto;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class PostService {

    private final RestClient restClient;

    public PostService(RestClient restClient) {
        this.restClient = restClient;
    }


    public PostDto[] getAllPosts() {

        PostDto[] response = restClient
                .get()
                .uri("https://jsonplaceholder.typicode.com/posts")
                .retrieve()
                .body(PostDto[].class);

        return response;
    }
}
