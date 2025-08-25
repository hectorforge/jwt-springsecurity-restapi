package com.hector.forge.mssecproducts.jwt;

import com.hector.forge.mssecproducts.dto.JwtPayload;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Date;
import java.util.UUID;
import java.util.function.Function;

@Service
@Slf4j
public class JwtUtil {

    private SecretKey key;

    @Value("${jwt.secret}")
    private String secretJwtString;

    @Value("${jwt.expiration-seconds}")
    private long expirationSeconds;

    @PostConstruct
    private void init() {
        this.key = Keys.hmacShaKeyFor(secretJwtString.getBytes(StandardCharsets.UTF_8));
    }

    // ------------------ GENERATE TOKEN ------------------
    public String generateToken(Long userId, String name, String rol, String email) {
        Instant now = Instant.now();
        Instant exp = now.plusSeconds(expirationSeconds);

        return Jwts.builder()
                .subject(userId.toString())
                .claim("name", name)
                .claim("email", email)
                .claim("rol", rol)
                .issuedAt(Date.from(now))
                .expiration(Date.from(exp))
                .signWith(key)
                .compact();
    }

    // ------------------ EXTRACT PAYLOAD ------------------
    public JwtPayload extractPayload(String token) {
        Claims claims = parseClaims(token);

        return new JwtPayload(
                claims.getSubject(),
                claims.get("name", String.class),
                claims.get("email", String.class),
                claims.get("rol", String.class),
                claims.getIssuedAt().toInstant(),
                claims.getExpiration().toInstant()
        );
    }

    // ------------------ CLAIM HELPERS ------------------
    public String extractUsername(String token) {
        return extractClaim(token, claims -> claims.get("email", String.class));
    }

    public Instant extractExpiration(String token) {
        return extractClaim(token, claims -> claims.getExpiration().toInstant());
    }

    public <T> T extractClaim(String token, Function<Claims, T> resolver) {
        Claims claims = parseClaims(token);
        return resolver.apply(claims);
    }

    private Claims parseClaims(String token) {
        return Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    // ------------------ VALIDATION ------------------
    public boolean isTokenValid(String token) {
        try {
            JwtPayload payload = extractPayload(token);
            return payload.exp().isAfter(Instant.now());
        } catch (Exception e) {
            log.error("Invalid token", e);
            return false;
        }
    }

    public boolean isTokenExpired(String token) {
        return extractExpiration(token).isBefore(Instant.now());
    }

    public long getExpirationSeconds() {
        return expirationSeconds;
    }
}