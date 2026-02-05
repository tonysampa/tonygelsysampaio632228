package com.example.musicapi.controller;

import com.example.musicapi.dto.ArtistRequest;
import com.example.musicapi.dto.ArtistResponse;
import com.example.musicapi.model.Artist;
import com.example.musicapi.model.ArtistType;
import com.example.musicapi.service.ArtistService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/artists")
public class ArtistController {
    private final ArtistService artistService;

    public ArtistController(ArtistService artistService) {
        this.artistService = artistService;
    }

    @GetMapping
    public List<ArtistResponse> list(
        @RequestParam(value = "name", required = false) String name,
        @RequestParam(value = "type", required = false) ArtistType type,
        @RequestParam(value = "sort", defaultValue = "asc") String sort) {
        Sort.Direction direction = sort.equalsIgnoreCase("desc") ? Sort.Direction.DESC : Sort.Direction.ASC;
        List<Artist> artists = artistService.findArtists(name, type, Sort.by(direction, "name"));
        return artists.stream()
            .map(artist -> new ArtistResponse(artist.getId(), artist.getName(), artist.getType()))
            .toList();
    }

    @PostMapping
    public ArtistResponse create(@Valid @RequestBody ArtistRequest request) {
        Artist artist = artistService.create(request);
        return new ArtistResponse(artist.getId(), artist.getName(), artist.getType());
    }

    @PutMapping("/{id}")
    public ArtistResponse update(@PathVariable Long id, @Valid @RequestBody ArtistRequest request) {
        Artist artist = artistService.update(id, request);
        return new ArtistResponse(artist.getId(), artist.getName(), artist.getType());
    }
}
