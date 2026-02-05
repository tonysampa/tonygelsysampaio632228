package com.example.musicapi.service;

import com.example.musicapi.dto.AlbumRequest;
import com.example.musicapi.model.Album;
import com.example.musicapi.model.Artist;
import com.example.musicapi.repository.AlbumRepository;
import com.example.musicapi.repository.ArtistRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

class AlbumServiceTest {
    @Test
    void createAlbum() {
        AlbumRepository albumRepository = Mockito.mock(AlbumRepository.class);
        ArtistRepository artistRepository = Mockito.mock(ArtistRepository.class);
        AlbumService service = new AlbumService(albumRepository, artistRepository);

        Artist artist = new Artist();
        artist.setId(1L);

        when(artistRepository.findById(1L)).thenReturn(Optional.of(artist));

        Album saved = new Album();
        saved.setId(10L);
        saved.setArtist(artist);
        saved.setTitle("Title");

        when(albumRepository.save(any(Album.class))).thenReturn(saved);

        AlbumRequest request = new AlbumRequest();
        request.setArtistId(1L);
        request.setTitle("Title");

        Album result = service.create(request);
        assertThat(result.getId()).isEqualTo(10L);
        assertThat(result.getTitle()).isEqualTo("Title");
    }
}
