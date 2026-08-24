package com.example.ExternalApiIntegration.service;

import com.example.ExternalApiIntegration.dto.AlbumsDto;
import com.example.ExternalApiIntegration.dto.ComentDto;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
@Service
public class AlbumsService {
    private final RestClient restClient;

    public AlbumsService(RestClient restClient){
        this.restClient=restClient;
    }
    public AlbumsDto[] getAlbums() {

        AlbumsDto[] response = restClient
                .get()
                .uri("https://jsonplaceholder.typicode.com/albums")
                .retrieve()
                .body(AlbumsDto[].class);

        return response;
    }

}
