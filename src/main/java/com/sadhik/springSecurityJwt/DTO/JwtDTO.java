package com.sadhik.springSecurityJwt.DTO;

import java.time.Instant;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record JwtDTO(
    String accessToken,
    String tokenType,
    long expiresIn,
    Instant issuedAt,
    String username,
    String refreshToken
) {
    public static JwtDTO of(String accessToken,
                                     long expiresInSeconds,
                                     String username,
                                     String refreshToken) {
        return new JwtDTO(
            accessToken,
            "Bearer",
            expiresInSeconds,
            Instant.now(),
            username,
            refreshToken
        );
    }
}