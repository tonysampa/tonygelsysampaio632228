package com.example.musicapi.dto;

public class AuthResponse {
    private String accessToken;
    private String refreshToken;
    private long accessExpiresInSeconds;

    public AuthResponse(String accessToken, String refreshToken, long accessExpiresInSeconds) {
        this.accessToken = accessToken;
        this.refreshToken = refreshToken;
        this.accessExpiresInSeconds = accessExpiresInSeconds;
    }

    public String getAccessToken() {
        return accessToken;
    }

    public String getRefreshToken() {
        return refreshToken;
    }

    public long getAccessExpiresInSeconds() {
        return accessExpiresInSeconds;
    }
}
