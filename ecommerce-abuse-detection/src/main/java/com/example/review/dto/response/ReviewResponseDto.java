package com.example.review.dto.response;

import com.example.review.domain.Review;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class ReviewResponseDto {

    private final Long reviewId;
    private final Long itemId;
    private final Double rating;
    private final String text;
    private final LocalDateTime createdAt;


    // ======================================================
    // Convert Review Entity to Response DTO
    // ======================================================
    public ReviewResponseDto(Review review) {

        this.reviewId = review.getReviewId();
        this.itemId = review.getItemId();
        this.rating = review.getRating();
        this.text = review.getText();
        this.createdAt = review.getCreatedAt();
    }
}