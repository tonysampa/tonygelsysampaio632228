package com.example.musicapi.dto;

import com.example.musicapi.model.ArtistType;

public class ArtistResponse {
    private Long id;
    private String name;
    private ArtistType type;

    public ArtistResponse(Long id, String name, ArtistType type) {
        this.id = id;
        this.name = name;
        this.type = type;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public ArtistType getType() {
        return type;
    }
}
