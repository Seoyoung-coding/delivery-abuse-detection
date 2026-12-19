package com.example.customer.domain;

import com.example.user.domain.User;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.AccessLevel;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long customerId;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    public Customer(User user) {
        this.user = user;
    }

    @Column(nullable = false)
    private int abuseCount = 0;

    public void increaseAbuseCount() {
        this.abuseCount++;
    }
}