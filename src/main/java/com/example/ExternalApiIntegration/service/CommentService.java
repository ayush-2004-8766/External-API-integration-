package com.example.ExternalApiIntegration.service;
import com.example.ExternalApiIntegration.dto.ComentDto;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class CommentService {

    private final RestClient restClient;

    public CommentService(RestClient restClient) {
        this.restClient = restClient;
    }

    public ComentDto[] getComments() {

        ComentDto[] response = restClient
                .get()
                .uri("https://jsonplaceholder.typicode.com/comments")
                .retrieve()
                .body(ComentDto[].class);

        return response;
    }
}
