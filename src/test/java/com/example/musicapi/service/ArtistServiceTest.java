package com.example.musicapi.service;

import com.example.musicapi.dto.ArtistRequest;
import com.example.musicapi.model.Artist;
import com.example.musicapi.model.ArtistType;
import com.example.musicapi.repository.ArtistRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.data.domain.Sort;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

class ArtistServiceTest {
    @Test
    void createArtist() {
        ArtistRepository repository = Mockito.mock(ArtistRepository.class);
        ArtistService service = new ArtistService(repository);

        ArtistRequest request = new ArtistRequest();
        request.setName("Test");
        request.setType(ArtistType.SINGER);

        Artist saved = new Artist();
        saved.setId(1L);
        saved.setName("Test");
        saved.setType(ArtistType.SINGER);

        when(repository.save(any(Artist.class))).thenReturn(saved);

        Artist result = service.create(request);
        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getName()).isEqualTo("Test");
    }

    @Test
    void listArtistsByName() {
        ArtistRepository repository = Mockito.mock(ArtistRepository.class);
        ArtistService service = new ArtistService(repository);

        when(repository.findByNameContainingIgnoreCase(any(), any(Sort.class)))
            .thenReturn(List.of(new Artist()));

        List<Artist> result = service.findArtists("serj", null, Sort.by("name"));
        assertThat(result).hasSize(1);
    }
}
