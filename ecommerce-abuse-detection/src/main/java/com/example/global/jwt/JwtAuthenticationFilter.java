package com.example.global.jwt;

import com.example.global.enums.Role;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;

import java.io.IOException;
import java.util.List;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtTokenProvider jwtTokenProvider;

    // =====================================================================================================
    // 1. doFilterInternal()
    // =====================================================================================================
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        String token = resolveToken(request);

        // ======================================================================
        // 3. Extract user information
        // ======================================================================
        if (token != null && jwtTokenProvider.validateToken(token)) {

            Long userId = jwtTokenProvider.getUserId(token);
            Role role = jwtTokenProvider.getRole(token);

            // Role object
            SimpleGrantedAuthority authority = new SimpleGrantedAuthority("ROLE_" + role.name());

            // authentication object
            UsernamePasswordAuthenticationToken authentication =
                    new UsernamePasswordAuthenticationToken(
                            userId, // principal (사용자가 누구?)
                            null, // credentials (인증 증명 - 비번)
                            List.of(authority) // authorities (어떤 권한인지?)
                    );

            // Register authentication
            SecurityContextHolder.getContext()
                    .setAuthentication(authentication);
        }

        filterChain.doFilter(request, response);
    }

    // =====================================================================================================
    // 2. resolveToken() : Extract raw token string by removing "Bearer " prefix from the request header
    // =====================================================================================================
    public String resolveToken(HttpServletRequest request) { // Standard form
        String bearerToken = request.getHeader("Authorization");
        if (StringUtils.hasText(bearerToken) && bearerToken.startsWith("Bearer ")) {
            return bearerToken.substring(7); // "Bearer " 이후의 순수 토큰만 추출
        }
        return null;
    }
}