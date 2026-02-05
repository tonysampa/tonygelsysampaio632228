package com.example.musicapi.dto;

public class CoverResponse {
    private Long id;
    private String url;
    private String originalFilename;

    public CoverResponse(Long id, String url, String originalFilename) {
        this.id = id;
        this.url = url;
        this.originalFilename = originalFilename;
    }

    public Long getId() {
        return id;
    }

    public String getUrl() {
        return url;
    }

    public String getOriginalFilename() {
        return originalFilename;
    }
}
