package com.example.review.domain;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Review {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long reviewId;

    @Column(nullable = false)
    private Long customerId;

    @Column(nullable = false)
    private Long itemId;

    @Column(nullable = false)
    private Double rating;

    @Column(nullable = false, length = 100)
    private String text;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;


    public Review (
            Long customerId,
            Long itemId,
            Double rating,
            String text,
            LocalDateTime createdAt
    ) {
        this.itemId = itemId;
        this.customerId = customerId;
        this.rating = rating;
        this.text = text;
        this.createdAt = createdAt;
    }

    // edit reviews
    public void update(Double rating, String text) {
        this.rating = rating;
        this.text = text;
    }
}
