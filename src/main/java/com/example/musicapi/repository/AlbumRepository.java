package com.example.musicapi.repository;

import com.example.musicapi.model.Album;
import com.example.musicapi.model.ArtistType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface AlbumRepository extends JpaRepository<Album, Long> {
    @Query("select a from Album a join a.artist ar where (:artistType is null or ar.type = :artistType)")
    Page<Album> findByArtistType(@Param("artistType") ArtistType artistType, Pageable pageable);
}
