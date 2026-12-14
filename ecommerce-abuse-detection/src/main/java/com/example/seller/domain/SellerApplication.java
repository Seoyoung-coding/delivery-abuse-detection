package com.example.seller.domain;

import com.example.customer.domain.Customer;
import com.example.seller.enums.SellerApplicationStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor
public class SellerApplication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long sellerId;

    // 2. 신청한 Customer
    @ManyToOne
    @JoinColumn(
            name = "customer_id",
            nullable = false
    )
    private Customer customer;

    @Column(nullable = false)
    private String storeName;

    private String description;
    private String address;

    // 신청 상태
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SellerApplicationStatus status;


    public SellerApplication(
            Customer customer,
            String storeName,
            String description,
            String address
    ) {

        this.customer = customer;
        this.storeName = storeName;
        this.description = description;
        this.address = address;

        // 0. All initial applications are automatically placed in a pending.
        this.status = SellerApplicationStatus.PENDING;
    }

    // 1. approved
    public void approve() {
        this.status = SellerApplicationStatus.APPROVED;
    }

    // 2. rejected
    public void reject() {
        this.status = SellerApplicationStatus.REJECTED;
    }

    // checkStatus()
    public void checkStatus() {
        if (this.status != SellerApplicationStatus.PENDING) {
            throw new IllegalStateException(
                    "This application has already been processed."
            );
        }
    }
}