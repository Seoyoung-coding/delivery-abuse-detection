package com.example.admin.dto.response;

import com.example.global.enums.Role;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class AdminLoginResponse {
    private String token;
    private Role role;
}