package com.example.user.service;

import com.example.global.jwt.JwtTokenProvider;
import com.example.user.domain.User;
import com.example.user.dto.request.LoginRequest;
import com.example.user.dto.request.PasswordChangeRequest;
import com.example.user.dto.request.SignupRequest;
import com.example.user.dto.response.AuthResponse;
import com.example.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;

    // Signup
    @Transactional
    public void signup(SignupRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Email is already in use");
        }

        String encodedPassword = passwordEncoder.encode(request.getPassword());

        // 생성자에서 Role.CUSTOMER가 자동으로 부여됨
        User user = User.builder()
                .email(request.getEmail())
                .password(encodedPassword)
                .build();

        userRepository.save(user);
    }

    // 2. 로그인 (JWT 토큰 발급)
    public AuthResponse login(LoginRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new IllegalArgumentException("Invalid email or password"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new IllegalArgumentException("Invalid email or password");
        }

        // userId와 role을 담아 토큰 생성
        String token = jwtTokenProvider.createToken(user.getUserId(), user.getRole());

        // message와 token 2개 인자를 모두 전달
        return new AuthResponse("Login successful", token);
    }

//
//    // 3. 내 이메일 조회
//    public String getMyEmail(Long userId) {
//        User user = findUserById(userId);
//        return user.getEmail();
//    }

//    // 4. 회원 탈퇴
//    @Transactional
//    public void deleteMyAccount(Long userId) {
//        User user = findUserById(userId);
//        userRepository.delete(user);
//        // 참고: Soft Delete를 사용 중이라면 user.delete() 같은 상태 변경 메서드로 교체하세요.
//    }
//
//    // 6. Password 변경
//    @Transactional
//    public void changePassword(Long userId, PasswordChangeRequest request) {
//        User user = findUserById(userId);
//
//        // 기존 비밀번호 확인 로직이 필요하다면 추가
//        if (!passwordEncoder.matches(request.getCurrentPassword(), user.getPassword())) {
//            throw new IllegalArgumentException("Current password does not match");
//        }
//
//        String encodedNewPassword = passwordEncoder.encode(request.getNewPassword());
//        user.changePassword(encodedNewPassword);
//    }
//
//    // 공통 사용자 조회 헬퍼 메서드
//    private User findUserById(Long userId) {
//        return userRepository.findById(userId)
//                .orElseThrow(() -> new IllegalArgumentException("User not found"));
//    }
}
