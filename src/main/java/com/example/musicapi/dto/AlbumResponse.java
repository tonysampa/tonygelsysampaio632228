package com.example.musicapi.dto;

import com.example.musicapi.model.ArtistType;
import java.time.Instant;

public class AlbumResponse {
    private Long id;
    private String title;
    private Long artistId;
    private String artistName;
    private ArtistType artistType;
    private Instant createdAt;

    public AlbumResponse(Long id, String title, Long artistId, String artistName, ArtistType artistType, Instant createdAt) {
        this.id = id;
        this.title = title;
        this.artistId = artistId;
        this.artistName = artistName;
        this.artistType = artistType;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public Long getArtistId() {
        return artistId;
    }

    public String getArtistName() {
        return artistName;
    }

    public ArtistType getArtistType() {
        return artistType;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
