package com.example.musicapi.security;

import io.jsonwebtoken.Claims;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class TokenServiceTest {
    @Test
    void createAndParseToken() {
        TokenService tokenService = new TokenService("test-secret-test-secret-test-secret", 5, 60);
        String token = tokenService.createAccessToken("user1");
        Claims claims = tokenService.parse(token);
        assertThat(claims.getSubject()).isEqualTo("user1");
    }
}
