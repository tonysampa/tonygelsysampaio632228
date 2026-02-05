package com.example.musicapi.controller;

import com.example.musicapi.dto.RegionalResponse;
import com.example.musicapi.model.Regional;
import com.example.musicapi.service.RegionalService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/regionais")
public class RegionalController {
    private final RegionalService regionalService;

    public RegionalController(RegionalService regionalService) {
        this.regionalService = regionalService;
    }

    @GetMapping
    public List<RegionalResponse> list() {
        return regionalService.listAll().stream()
            .map(regional -> new RegionalResponse(regional.getRegionalId(), regional.getExternalId(), regional.getNome(), regional.isAtivo()))
            .toList();
    }

    @PostMapping("/sync")
    public List<RegionalResponse> sync() {
        List<Regional> updated = regionalService.sync();
        return updated.stream()
            .map(regional -> new RegionalResponse(regional.getRegionalId(), regional.getExternalId(), regional.getNome(), regional.isAtivo()))
            .toList();
    }
}
