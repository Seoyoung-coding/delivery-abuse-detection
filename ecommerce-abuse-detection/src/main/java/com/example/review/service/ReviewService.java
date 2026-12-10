package com.example.review.service;

import com.example.review.domain.Review;
import com.example.review.dto.request.ReviewRequestDto;
import com.example.review.dto.response.ReviewResponseDto;
import com.example.review.repository.ReviewRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;
import org.springframework.security.access.AccessDeniedException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;


@Service
@RequiredArgsConstructor
public class ReviewService {

    private final ReviewRepository reviewRepository;


    // ======================================================
    // 1. Create Review
    // ======================================================
    @Transactional
    public Long createReview(
            Long userId,
            ReviewRequestDto request
    ) {

        // Check authenticated user
        if (userId == null) {
            throw new AccessDeniedException(
                    "Authentication is required."
            );
        }

        // Create Review
        Review review = new Review(
                userId,
                request.getItemId(),
                request.getRating(),
                request.getText(),
                LocalDateTime.now()
        );

        // Save Review
        Review savedReview = reviewRepository.save(review);

        return savedReview.getReviewId();
    }


    // ======================================================
    // 2. View Individual Review
    // ======================================================
    @Transactional(readOnly = true)
    public Review getReview(Long reviewId) {

        return findReviewById(reviewId);
    }


    // ======================================================
    // 3. Update Review
    // ======================================================
    @Transactional
    public void updateReview(
            Long userId,
            Long reviewId,
            ReviewRequestDto request
    ) {

        // Find Review
        Review review = findReviewById(reviewId);

        // Verify Review Ownership
        validateReviewOwner(review, userId);

        // Update Review
        review.update(
                request.getRating(),
                request.getText()
        );
    }


    // ======================================================
    // 4. Delete Review
    // ======================================================
    @Transactional
    public void deleteReview(
            Long userId,
            Long reviewId
    ) {

        Review review = findReviewById(reviewId);
        validateReviewOwner(review, userId);
        reviewRepository.delete(review);
    }


    // ======================================================
    // 5. View All Reviews for a Specific Product
    // ======================================================
    @Transactional(readOnly = true)
    public List<ReviewResponseDto> getReviewsByItem(Long itemId) {
        List<Review> reviews =
                reviewRepository.findByItemId(itemId);

        return reviews.stream()
                .map(ReviewResponseDto::new)
                .toList();
    }


    // ======================================================
    // 6. View My Reviews
    // ======================================================
    @Transactional(readOnly = true)
    public List<ReviewResponseDto> getMyReviews(Long customerId) {

        List<Review> reviews =
                reviewRepository.findByCustomerId(customerId);

        return reviews.stream()
                .map(ReviewResponseDto::new)
                .toList();
    }


    // ======================================================
    // Helper Method 1 : Find Review
    // ======================================================
    private Review findReviewById(Long reviewId) {

        return reviewRepository.findById(reviewId)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Review does not exist. ID=" + reviewId
                        )
                );
    }


    // ======================================================
    // Helper Method 2 : Verify Review Ownership
    // ======================================================
    private void validateReviewOwner(
            Review review,
            Long userId
    ) {
        if (userId == null ||
                !Objects.equals(review.getCustomerId(), userId)) {
            throw new AccessDeniedException("You are not the owner of this review.");
        }
    }
}