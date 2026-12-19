package com.example.user.domain;

import com.example.global.enums.Role;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED) // JPA 기본 생성자 보호 권장
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    // ===================================================================
    // Signup
    // ===================================================================
    @Builder
    public User(String email, String password) {
        this.email = email;
        this.password = password;
        this.role = Role.CUSTOMER;
    }

    // ===================================================================
    // Method to be called for status changes upon seller approval
    // ===================================================================
    public void promoteToSeller() {
        if (this.role != Role.CUSTOMER) {
            throw new IllegalStateException("Only customers can become sellers.");
        }
        this.role = Role.SELLER;
    }

    // ===================================================================
    // Change email & Password
    // ===================================================================
    public void changePassword(String encodedPassword) {
        this.password = encodedPassword;
    }
    public void changeEmail(String email) {
        this.email = email;
    }

    // Delete, Ban, AbuseCount...

}
