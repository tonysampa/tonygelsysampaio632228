package com.example.musicapi.service;

import com.example.musicapi.dto.RegionalExternalDto;
import com.example.musicapi.model.Regional;
import com.example.musicapi.repository.RegionalRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;

@Service
public class RegionalService {
    private final RegionalRepository regionalRepository;
    private final RestTemplate restTemplate;
    private final String regionaisUrl;

    public RegionalService(RegionalRepository regionalRepository,
                           RestTemplate restTemplate,
                           @Value("${app.regionais.url}") String regionaisUrl) {
        this.regionalRepository = regionalRepository;
        this.restTemplate = restTemplate;
        this.regionaisUrl = regionaisUrl;
    }

    public List<Regional> listAll() {
        return regionalRepository.findAll();
    }

    public List<Regional> sync() {
        RegionalExternalDto[] external = restTemplate.getForObject(regionaisUrl, RegionalExternalDto[].class);
        List<RegionalExternalDto> externalList = external == null ? List.of() : Arrays.asList(external);

        Map<Integer, String> externalMap = new HashMap<>();
        for (RegionalExternalDto dto : externalList) {
            if (dto.getId() != null) {
                externalMap.put(dto.getId(), dto.getNome());
            }
        }

        List<Regional> active = regionalRepository.findByAtivoTrue();
        for (Regional regional : active) {
            if (!externalMap.containsKey(regional.getExternalId())) {
                regional.setAtivo(false);
                regionalRepository.save(regional);
            }
        }

        List<Regional> updated = new ArrayList<>();
        for (Map.Entry<Integer, String> entry : externalMap.entrySet()) {
            Integer externalId = entry.getKey();
            String nome = entry.getValue();
            Optional<Regional> activeRegional = regionalRepository.findFirstByExternalIdAndAtivoTrue(externalId);
            if (activeRegional.isPresent()) {
                Regional current = activeRegional.get();
                if (!Objects.equals(current.getNome(), nome)) {
                    current.setAtivo(false);
                    regionalRepository.save(current);
                    Regional newRegional = new Regional();
                    newRegional.setExternalId(externalId);
                    newRegional.setNome(nome);
                    newRegional.setAtivo(true);
                    updated.add(regionalRepository.save(newRegional));
                } else {
                    updated.add(current);
                }
            } else {
                Regional newRegional = new Regional();
                newRegional.setExternalId(externalId);
                newRegional.setNome(nome);
                newRegional.setAtivo(true);
                updated.add(regionalRepository.save(newRegional));
            }
        }

        return updated;
    }
}
