package com.example.musicapi.service;

import com.example.musicapi.dto.AlbumRequest;
import com.example.musicapi.model.Album;
import com.example.musicapi.model.Artist;
import com.example.musicapi.model.ArtistType;
import com.example.musicapi.repository.AlbumRepository;
import com.example.musicapi.repository.ArtistRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class AlbumService {
    private final AlbumRepository albumRepository;
    private final ArtistRepository artistRepository;

    public AlbumService(AlbumRepository albumRepository, ArtistRepository artistRepository) {
        this.albumRepository = albumRepository;
        this.artistRepository = artistRepository;
    }

    public Page<Album> list(ArtistType artistType, Pageable pageable) {
        return albumRepository.findByArtistType(artistType, pageable);
    }

    public Album create(AlbumRequest request) {
        Artist artist = artistRepository.findById(request.getArtistId())
            .orElseThrow(() -> new IllegalArgumentException("Artist not found"));
        Album album = new Album();
        album.setTitle(request.getTitle());
        album.setArtist(artist);
        return albumRepository.save(album);
    }

    public Album update(Long id, AlbumRequest request) {
        Album album = albumRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Album not found"));
        Artist artist = artistRepository.findById(request.getArtistId())
            .orElseThrow(() -> new IllegalArgumentException("Artist not found"));
        album.setTitle(request.getTitle());
        album.setArtist(artist);
        return albumRepository.save(album);
    }

    public Album getById(Long id) {
        return albumRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Album not found"));
    }
}
