package com.example.musicapi.repository;

import com.example.musicapi.model.Artist;
import com.example.musicapi.model.ArtistType;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ArtistRepository extends JpaRepository<Artist, Long> {
    List<Artist> findByNameContainingIgnoreCase(String name, Sort sort);
    List<Artist> findByType(ArtistType type, Sort sort);
}
