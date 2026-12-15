package com.example.global.jwt;

import com.example.global.security.AuthUser;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.Authentication;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Component;
import javax.crypto.SecretKey;
import com.example.global.enums.Role;
import java.util.Date;
import java.util.List;


@Component
public class JwtTokenProvider {

    private final SecretKey key;

    public JwtTokenProvider(@Value("${jwt.secret}") String secret) {
        this.key = Keys.hmacShaKeyFor(
                Decoders.BASE64.decode(secret)
        );
    }

    // =======================================================================
    // 1. createToken() : Issue a JWT based on the role.
    // =======================================================================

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
                .signWith(key) // 3. Secret Key
                .compact();
    }

    // =======================================================================
    // 2. validateToken() : Validating the JWT sent by the user to the server
    // =======================================================================

    public boolean validateToken(String token) {
            try {
                Jwts.parser()   // JJWT library
                        .verifyWith(key)
                        .build()
                        .parseSignedClaims(token);
                return true;

            } catch (JwtException | IllegalArgumentException e) {
                return false;
            }
        }

    // =======================================================================
    // 3. getClaims() : extracting claims
    // =======================================================================

    private Claims getClaims(String token) {
        return Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }


    // =======================================================================
    // 4. getId() & getRole()
    // =======================================================================

    public Long getUserId(String token) {
        return Long.valueOf(getClaims(token).getSubject());
    }

    public Role getRole(String token) {
        return Role.valueOf(
                getClaims(token).get("role", String.class)
        );
    }

    // =======================================================================
    // 5. getAuthentication() : JWT 토큰에서 인증 객체(Authentication) 생성
    // =======================================================================
    public Authentication getAuthentication(String token) {
        Long userId = getUserId(token);
        Role role = getRole(token);

        AuthUser authUser = new AuthUser(userId, role);

        List<GrantedAuthority> authorities = List.of(
                new SimpleGrantedAuthority("ROLE_" + role.name())
        );

        return new UsernamePasswordAuthenticationToken(authUser, "", authorities);
    }
}
