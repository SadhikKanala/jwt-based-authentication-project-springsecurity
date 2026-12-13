package com.sadhik.springSecurityJwt.Model;

import java.util.Date;
import java.util.Map;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtility {

        private final long accessTokenExpirationMs;   // or read from config
public JwtUtility(@Value("${app.jwt.expiration-ms:3600000}") long accessTokenExpirationMs)   {
         this.accessTokenExpirationMs = accessTokenExpirationMs;
    }

    private static final String SECRET_KEY = "my-super-secret-key-for-jwt-signing-at-least-32-chars-change-in-prod";
    
    public String generateToken(Map<String, String> extraClaims, String userName, long expireInterval) {
  return Jwts
             .builder()
             .claims().add(extraClaims)
             .and()
             .subject(userName)
             .issuedAt(new Date(System.currentTimeMillis()))
             .expiration(new Date(System.currentTimeMillis() + expireInterval))
             .signWith(getSignInKey())
             .compact();
 }
 
    private SecretKey getSignInKey() {
  byte[] keyBytes = SECRET_KEY.getBytes();
        return Keys.hmacShaKeyFor(keyBytes);
    }

public String getUserName(String token) {
  Claims claims = extractAllClaims(token);
  return claims.getSubject();
 }
 
 public boolean isTokenExpired(String token) {
    try {
        return extractAllClaims(token).getExpiration().before(new Date());
    } catch (ExpiredJwtException e) {
        return true;
    } catch (JwtException | IllegalArgumentException e) {
        return true;   // unparseable = treat as expired
    }
}
 
 private Claims extractAllClaims(String token) {
    // Extract claims after signature verification 
    return Jwts
              .parser()
              .verifyWith(getSignInKey())
              .build()
              .parseSignedClaims(token)
              .getPayload();
    }

     public boolean isValid(String token, String username) {
        try {
            Claims claims = extractAllClaims(token);   // throws on bad signature / expiry
            return claims.getSubject().equals(username)
                    && claims.getExpiration().after(new Date());
        } catch (JwtException | IllegalArgumentException e) {
            // ExpiredJwtException, SignatureException, MalformedJwtException,
            // UnsupportedJwtException, IllegalArgumentException (empty token)
            return false;
        }
    }

public long getAccessTokenExpirationSeconds() {
    return accessTokenExpirationMs / 1000;
}

public String generateToken(String userName) {
    return generateToken(Map.of(), userName, accessTokenExpirationMs);
}

}
