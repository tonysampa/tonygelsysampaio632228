package com.example.musicapi.repository;

import com.example.musicapi.model.AlbumCoverImage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AlbumCoverImageRepository extends JpaRepository<AlbumCoverImage, Long> {
    List<AlbumCoverImage> findByAlbumId(Long albumId);
}
