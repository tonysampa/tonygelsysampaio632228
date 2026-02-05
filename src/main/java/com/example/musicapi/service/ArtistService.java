package com.example.musicapi.service;

import com.example.musicapi.dto.ArtistRequest;
import com.example.musicapi.model.Artist;
import com.example.musicapi.model.ArtistType;
import com.example.musicapi.repository.ArtistRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ArtistService {
    private final ArtistRepository artistRepository;

    public ArtistService(ArtistRepository artistRepository) {
        this.artistRepository = artistRepository;
    }

    public List<Artist> findArtists(String name, ArtistType type, Sort sort) {
        if (name != null && !name.isBlank()) {
            return artistRepository.findByNameContainingIgnoreCase(name, sort);
        }
        if (type != null) {
            return artistRepository.findByType(type, sort);
        }
        return artistRepository.findAll(sort);
    }

    public Artist create(ArtistRequest request) {
        Artist artist = new Artist();
        artist.setName(request.getName());
        artist.setType(request.getType());
        return artistRepository.save(artist);
    }

    public Artist update(Long id, ArtistRequest request) {
        Artist artist = artistRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Artist not found"));
        artist.setName(request.getName());
        artist.setType(request.getType());
        return artistRepository.save(artist);
    }
}
