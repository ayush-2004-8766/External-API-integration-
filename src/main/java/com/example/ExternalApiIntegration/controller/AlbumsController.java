package com.example.ExternalApiIntegration.controller;
import com.example.ExternalApiIntegration.dto.AlbumsDto;
import com.example.ExternalApiIntegration.service.AlbumsService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class AlbumsController {

    private final AlbumsService albumsService;

    public AlbumsController(AlbumsService albumsService) {
        this.albumsService = albumsService;
    }

    @GetMapping("/albums")
    public AlbumsDto[] getAlbums() {

        return albumsService.getAlbums();
    }
}
