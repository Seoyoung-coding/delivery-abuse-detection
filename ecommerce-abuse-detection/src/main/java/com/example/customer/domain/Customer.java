package com.example.customer.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "customers")
@Getter
@Setter
@NoArgsConstructor
@Builder
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;


    // =========================
    // Signup
    // =========================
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
    public void changePassword(
            String encodedPassword
    ) {
        this.password =
                encodedPassword;
    }

    public void changeEmail(
            String email
    ) {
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