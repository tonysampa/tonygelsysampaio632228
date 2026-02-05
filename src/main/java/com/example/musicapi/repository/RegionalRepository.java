package com.example.musicapi.repository;

import com.example.musicapi.model.Regional;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RegionalRepository extends JpaRepository<Regional, Long> {
    List<Regional> findByAtivoTrue();
    Optional<Regional> findFirstByExternalIdAndAtivoTrue(Integer externalId);
    List<Regional> findByExternalId(Integer externalId);
}
