package com.example.musicapi.service;

import com.example.musicapi.dto.AuthResponse;
import com.example.musicapi.model.RefreshToken;
import com.example.musicapi.model.User;
import com.example.musicapi.repository.RefreshTokenRepository;
import com.example.musicapi.repository.UserRepository;
import com.example.musicapi.security.TokenService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

@Service
public class AuthService {
    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final RefreshTokenRepository refreshTokenRepository;
    private final TokenService tokenService;
    private final long refreshExpirationMinutes;

    public AuthService(AuthenticationManager authenticationManager,
                       UserRepository userRepository,
                       RefreshTokenRepository refreshTokenRepository,
                       TokenService tokenService,
                       @Value("${app.jwt.refresh-expiration-minutes}") long refreshExpirationMinutes) {
        this.authenticationManager = authenticationManager;
        this.userRepository = userRepository;
        this.refreshTokenRepository = refreshTokenRepository;
        this.tokenService = tokenService;
        this.refreshExpirationMinutes = refreshExpirationMinutes;
    }

    public AuthResponse login(String username, String password) {
        Authentication auth = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(username, password));
        String accessToken = tokenService.createAccessToken(auth.getName());
        String refreshTokenValue = tokenService.createRefreshToken(auth.getName());
        User user = userRepository.findByUsername(auth.getName())
            .orElseThrow(() -> new IllegalArgumentException("User not found"));
        RefreshToken refreshToken = new RefreshToken();
        refreshToken.setUser(user);
        refreshToken.setToken(refreshTokenValue);
        refreshToken.setExpiresAt(Instant.now().plus(refreshExpirationMinutes, ChronoUnit.MINUTES));
        refreshTokenRepository.save(refreshToken);
        return new AuthResponse(accessToken, refreshTokenValue, tokenService.getAccessExpirationSeconds());
    }

    public AuthResponse refresh(String refreshTokenValue) {
        try {
            String type = tokenService.parse(refreshTokenValue).get("type", String.class);
            if (!"refresh".equals(type)) {
                throw new IllegalArgumentException("Invalid refresh token");
            }
        } catch (Exception ex) {
            throw new IllegalArgumentException("Invalid refresh token");
        }
        RefreshToken stored = refreshTokenRepository.findByToken(refreshTokenValue)
            .orElseThrow(() -> new IllegalArgumentException("Refresh token not found"));
        if (stored.isRevoked() || stored.getExpiresAt().isBefore(Instant.now())) {
            throw new IllegalArgumentException("Refresh token expired or revoked");
        }
        stored.setRevoked(true);
        refreshTokenRepository.save(stored);

        String username = stored.getUser().getUsername();
        String newAccessToken = tokenService.createAccessToken(username);
        String newRefreshToken = tokenService.createRefreshToken(username);

        RefreshToken newToken = new RefreshToken();
        newToken.setUser(stored.getUser());
        newToken.setToken(newRefreshToken);
        newToken.setExpiresAt(Instant.now().plus(refreshExpirationMinutes, ChronoUnit.MINUTES));
        refreshTokenRepository.save(newToken);
        return new AuthResponse(newAccessToken, newRefreshToken, tokenService.getAccessExpirationSeconds());
    }
}
