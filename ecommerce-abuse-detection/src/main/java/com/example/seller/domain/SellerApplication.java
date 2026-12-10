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

    // 3. 등록하려는 Store 이름
    @Column(nullable = false)
    private String storeName;

    // 4. Store 설명
    private String description;

    // 5. Store 주소
    private String address;

    // 6. 신청 상태
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SellerApplicationStatus status;

    // 7. Seller 신청 생성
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