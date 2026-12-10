package com.example.seller.domain;

import com.example.customer.domain.Customer;

import jakarta.persistence.*;

import lombok.Getter;
import lombok.NoArgsConstructor;


@Entity
@Getter
@NoArgsConstructor
public class Seller {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long sellerId;


    // =========================
    // Seller와 연결된 Customer
    // =========================

    @OneToOne
    @JoinColumn(
            name = "customer_id",
            nullable = false,
            unique = true
    )
    private Customer customer;

    @Column(nullable = false)
    private String email;


    // =========================
    // Seller 생성
    // =========================

    public Seller(
            Customer customer
    ) {

        this.customer =
                customer;

        this.email =
                customer.getEmail();
    }
}