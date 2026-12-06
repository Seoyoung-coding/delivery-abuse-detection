package com.example.customer.domain;

import com.example.global.enums.Role;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "customers")
@Getter
@Setter
@NoArgsConstructor
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long customerId;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role = Role.CUSTOMER;


    // ==============================================
    // Signup
    // ==============================================
    public Customer(
            String email,
            String password
    ) {
        this.email =
                email;
        this.password =
                password;
    }


    // =========================
    // Change email & Password
    // =========================
    public void changePassword(String encodedPassword) {
        this.password =
                encodedPassword;
    }

    public void changeEmail(String email) {
        this.email =
                email;
    }


    // =========================
    // Delete
    // =========================

    // hard delete, soft delete, LocalDateTime, is_deleted ...

    // =========================
    // Ban
    // =========================
    // abuseCount...
}