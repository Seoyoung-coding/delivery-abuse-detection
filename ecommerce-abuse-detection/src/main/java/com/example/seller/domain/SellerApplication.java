package com.example.seller.domain;

import com.example.seller.enums.SellerApplicationStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import com.example.user.domain.User;


@Entity
@Getter
@NoArgsConstructor
public class SellerApplication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // DB가 행을 추가할 때마다 자동으로 1,2,3...
    private Long applicationId;

    @ManyToOne
    @JoinColumn(
            name = "customer_id",
            nullable = false
    )

    private User user;

    @Column(nullable = false)
    private String storeName;
    private String description;
    private String address;

    // 신청 상태
    @Enumerated(EnumType.STRING) // 자바의 Enum 값을 DB 테이블에 숫자가 아니라 글자 이름 그대로 저장
    @Column(nullable = false)
    private SellerApplicationStatus status;

    public SellerApplication(
            User user,
            String storeName,
            String description,
            String address
    ) {
        this.user = user;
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