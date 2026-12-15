package com.example.global.security;
import com.example.global.enums.Role;

public record AuthUser(
        Long userId,
        Role role) {}
