package com.example.musicapi.dto;

public class RegionalResponse {
    private Long regionalId;
    private Integer externalId;
    private String nome;
    private boolean ativo;

    public RegionalResponse(Long regionalId, Integer externalId, String nome, boolean ativo) {
        this.regionalId = regionalId;
        this.externalId = externalId;
        this.nome = nome;
        this.ativo = ativo;
    }

    public Long getRegionalId() {
        return regionalId;
    }

    public Integer getExternalId() {
        return externalId;
    }

    public String getNome() {
        return nome;
    }

    public boolean isAtivo() {
        return ativo;
    }
}
