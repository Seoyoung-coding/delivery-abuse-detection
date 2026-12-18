package com.example.admin.controller;

import com.example.admin.dto.request.AdminLoginRequest;
import com.example.admin.dto.response.AdminLoginResponse;
import com.example.admin.service.AdminAuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173") // 프론트 엔드에서 들어오는 걸 허락
public class AdminAuthController {

    private final AdminAuthService adminAuthService; // 진짜 일을 처리하는건 service


    @PostMapping("/login") // /api/admin/auth/login으로 아이디/비번을 들고 오면 실행하겠다.
    public ResponseEntity<AdminLoginResponse> login(@RequestBody AdminLoginRequest request)
    {
        AdminLoginResponse response = adminAuthService.adminLogin(
                request.getEmail(),
                request.getPassword()
        );
        return ResponseEntity.ok(response);
    }
}