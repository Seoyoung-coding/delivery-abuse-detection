package com.example.customer.service;

import com.example.abuse.domain.CustomerRiskProfile;
import com.example.abuse.repository.CustomerRiskProfileRepository;
import com.example.customer.domain.Customer;
import com.example.customer.dto.request.LoginRequest;
import com.example.customer.dto.request.PasswordChangeRequest;
import com.example.customer.dto.request.SignupRequest;
import com.example.customer.dto.response.AuthResponse;
import com.example.customer.repository.CustomerRepository;

import com.example.global.enums.Role;
import com.example.global.exception.CustomerNotFoundException;
import com.example.global.exception.DuplicateEmailException;
import com.example.global.exception.InvalidPasswordException;
import com.example.global.exception.InvalidTokenException;
import com.example.global.exception.LoginFailedException;

import com.example.global.jwt.JwtTokenProvider;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;
    private final CustomerRiskProfileRepository customerRiskProfileRepository;


    // ================================================================
    // signup
    // ================================================================

    public void signup(SignupRequest request) {
        String email = request.getEmail();
        String password = request.getPassword();

        // 1. Check if email exists
        if (customerRepository.existsByEmail(email)){
            throw new DuplicateEmailException("This email address is already registered");
        }

        // 2. Encode password
        String encodedPassword =
                passwordEncoder.encode(
                        password
                );

        // 3. Generate customer
        Customer customer =
                new Customer(
                        email,
                        encodedPassword
                );

        // 4. Save customer to DB
        customerRepository.save(
                customer
        );

        // 5. Create a default CustomerRiskProfile (0)
        Customer savedCustomer = customerRepository.save(customer);

        CustomerRiskProfile profile = new CustomerRiskProfile();
        profile.setCustomer(savedCustomer);
        customerRiskProfileRepository.save(profile);
    }


    // ================================================================
    // Login
    // ================================================================

    public AuthResponse login(LoginRequest request) {

        // Email match
        Customer customer = customerRepository
                .findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new LoginFailedException("Invalid email")
                );

        // Password match
        boolean passwordMatch =
                passwordEncoder.matches(
                        request.getPassword(),
                        customer.getPassword()
                );

        if (!passwordMatch) {
            throw new LoginFailedException("Invalid password");
        }


        // 4. 로그인 성공 → JWT 생성
        String token = jwtTokenProvider.createToken(
                customer.getId(),
                customer.getRole()
        );

        // 5. 응답 반환
        return new AuthResponse(
                "Login Success",
                token
        );
    }
}



//
//    // ============================================================
//    // Change password
//    // ============================================================
//    public void changePassword(
//            String authorizationHeader,
//            PasswordChangeRequest request
//    ) {
//
//        // =======================================
//        // 1. 현재 로그인 Customer 확인
//        // =======================================
//
//        Customer customer =
//                getCurrentCustomer(authorizationHeader);
//
//
//        // =========================
//        // 2. 현재 비밀번호 입력 확인
//        // =========================
//
//        if (
//                request.getCurrentPassword() == null ||
//                        request.getCurrentPassword().isBlank()
//        ) {
//
//            throw new InvalidPasswordException(
//                    "현재 비밀번호를 입력해주세요."
//            );
//        }
//
//
//        // =========================
//        // 3. 현재 비밀번호가 실제 비밀번호와 같은지 확인
//        // =========================
//
//        if (
//                !passwordEncoder.matches(
//                        request.getCurrentPassword(),
//                        customer.getPassword()
//                )
//        ) {
//
//            throw new InvalidPasswordException(
//                    "현재 비밀번호가 올바르지 않습니다."
//            );
//        }
//
//
//        // =========================
//        // 4. 새 비밀번호 입력 확인
//        // =========================
//
//        if (
//                request.getNewPassword() == null ||
//                        request.getNewPassword().isBlank()
//        ) {
//
//            throw new InvalidPasswordException(
//                    "새 비밀번호를 입력해주세요."
//            );
//        }
//
//
//        // =========================
//        // 5. 새 비밀번호 암호화
//        // =========================
//
//        String encodedPassword =
//                passwordEncoder.encode(
//                        request.getNewPassword()
//                );
//
//
//        // =========================
//        // 6. 비밀번호 변경
//        // =========================
//
//        customer.changePassword(
//                encodedPassword
//        );
//
//
//        // =========================
//        // 7. DB 저장
//        // =========================
//
//        customerRepository.save(customer);
//    }
//
//
//    // =========================
//    // 회원 탈퇴
//    // =========================
//    public void deleteMyAccount(
//            String authorizationHeader
//    ) {
//
//        Customer customer =
//                getCurrentCustomer(authorizationHeader);
//
//
//        customer.softDelete();
//
//
//        customerRepository.save(customer);
//    }
//
