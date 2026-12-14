package com.example.user.controller;

import com.example.global.security.AuthUser; // userId, role을 담은 Principal
import com.example.user.dto.request.LoginRequest;
import com.example.user.dto.request.PasswordChangeRequest;
import com.example.user.dto.request.SignupRequest;
import com.example.user.dto.response.AuthResponse;
import com.example.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class UserController {

    private final UserService userService;

    @PostMapping("/signup")
    public ResponseEntity<String> signup(@RequestBody SignupRequest request) {
        userService.signup(request);
        return ResponseEntity.ok("Registration successful");
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request) {
        AuthResponse response = userService.login(request);
        return ResponseEntity.ok(response);
    }

//    // 1. 현재 로그인한 사용자 정보 요청
//    @GetMapping("/me")
//    public ResponseEntity<String> me(@AuthenticationPrincipal AuthUser authUser) {
//        String email = userService.getMyEmail(authUser.userId());
//        return ResponseEntity.ok(email);
//    }
//
//    // 2. 현재 로그인한 사용자 회원 탈퇴
//    @DeleteMapping("/me")
//    public ResponseEntity<String> deleteMyAccount(@AuthenticationPrincipal AuthUser authUser) {
//        userService.deleteMyAccount(authUser.userId());
//        return ResponseEntity.ok("회원 탈퇴 성공");
//    }
//
//
//    // Password 변경
//    @PatchMapping("/me/password")
//    public ResponseEntity<String> changePassword(
//            @AuthenticationPrincipal AuthUser authUser,
//            @RequestBody PasswordChangeRequest request) {
//        userService.changePassword(authUser.userId(), request);
//        return ResponseEntity.ok("Password 변경 성공");
//    }
}
