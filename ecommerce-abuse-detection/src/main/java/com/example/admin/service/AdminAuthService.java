package com.example.admin.service;

import com.example.admin.domain.Admin;
import com.example.admin.dto.response.AdminLoginResponse;
import com.example.admin.repository.AdminRepository;
import com.example.global.jwt.JwtTokenProvider;

import lombok.RequiredArgsConstructor;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class AdminAuthService {

    private final AdminRepository adminRepository;
    private final JwtTokenProvider jwtTokenProvider;
    private final BCryptPasswordEncoder passwordEncoder =
            new BCryptPasswordEncoder();

    // ======================================================
    // 1. Admin : Login
    // ======================================================
    public AdminLoginResponse adminLogin(String email, String password) {

        // 1. Find Admin
        Admin admin = adminRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("Invalid email"));

        // 2. Verify Password
        if (!passwordEncoder.matches(password, admin.getPassword())){
            throw new IllegalArgumentException("Invalid password");}

        // 3. Generate JWT
        String token = jwtTokenProvider.createToken(
                admin.getAdminId(),
                admin.getRole()
        );

        // Token + Role 돌려주기
        return new AdminLoginResponse(token, admin.getRole());
    }
}