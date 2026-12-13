package com.sadhik.springSecurityJwt.DTO;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.Instant;


public class JWTUtilResponse {
    private String jwtToken;
    private String message;
    public JWTUtilResponse(String jwtToken, String message) {
        this.jwtToken = jwtToken;
        this.message = message;
    }
    public String getJwtToken() {
        return jwtToken;
    }
    public void setJwtToken(String jwtToken) {
        this.jwtToken = jwtToken;
}
    public String getMessage() {
        return message;
    }
    public void setMessage(String message) {
        this.message = message;
    }
}

// @JsonInclude(JsonInclude.Include.NON_NULL)
// public record JWTUtilResponse(
//     String accessToken,
//     String tokenType,
//     long expiresIn,
//     Instant issuedAt,
//     String username,
//     String refreshToken
// ) {
//     public static JWTUtilResponse of(String accessToken,
//                                      long expiresInSeconds,
//                                      String username,
//                                      String refreshToken) {
//         return new JWTUtilResponse(
//             accessToken,
//             "Bearer",
//             expiresInSeconds,
//             Instant.now(),
//             username,
//             refreshToken
//         );
//     }
// }

    

