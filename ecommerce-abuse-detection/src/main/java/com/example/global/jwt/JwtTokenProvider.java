package com.example.global.jwt;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import javax.crypto.SecretKey;
import javax.management.relation.Role;
import java.nio.charset.StandardCharsets;
import java.util.Date;


@Component
@RequiredArgsConstructor
public class JwtTokenProvider {

    private final String secretKey =
            "yamiyumi-secret-key-must-be-at-least-32-bytes-long";

    private final SecretKey key =
            Keys.hmacShaKeyFor(
                    secretKey.getBytes(
                            StandardCharsets.UTF_8
                    )
            );

    // =================================================
    // 1. createToken() : Issue a JWT based on the role.
    // =================================================

    public String createToken(Long userId, Role role) {

        // 2. Add JWT issuance and expiration time
        Date now = new Date();
        Date expiration = new Date(now.getTime() + 3600 * 1000); // The JWT expires after one hour

        // 1. library
        return Jwts.builder()
                .subject(userId.toString())
                .claim("role", role.name())
                .issuedAt(now)
                .expiration(expiration)
                .compact()
                .signWith(key); // 3. Secret Key
    }
}

// validateToken, getClaims, getUsername ...