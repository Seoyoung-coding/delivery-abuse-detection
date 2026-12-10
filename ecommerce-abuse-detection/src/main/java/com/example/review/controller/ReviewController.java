package com.example.review.controller;

import com.example.review.dto.request.ReviewRequestDto;
import com.example.review.dto.response.ReviewResponseDto;
import com.example.review.service.ReviewService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequiredArgsConstructor
@RequestMapping("/api/reviews")
public class ReviewController {

    private final ReviewService reviewService;


    // ======================================================
    // 1. Create Review = PostMapping
    // ======================================================
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public String createReview(
            @AuthenticationPrincipal Long customerId,
            @RequestBody ReviewRequestDto requestDto
    ) {
        reviewService.createReview(customerId, requestDto);

        return "Your review has been submitted.";
    }


    // ======================================================
    // 2. View Review = For Everyone
    // ======================================================
    @GetMapping("/item/{itemId}")
    @ResponseStatus(HttpStatus.OK)
    public List<ReviewResponseDto> getReviews(
            @PathVariable Long itemId
    ) {
        return reviewService.getReviewsByItem(itemId);
    }


    // ======================================================
    // 3. View Review = For Me
    // ======================================================
    @GetMapping("/my")
    @ResponseStatus(HttpStatus.OK)
    public List<ReviewResponseDto> myReviews(
            @AuthenticationPrincipal Long customerId
    ) {
        return reviewService.getMyReviews(customerId);
    }


    // ======================================================
    // 4. Delete Review = DeleteMapping
    // ======================================================
    @DeleteMapping("/{reviewId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteReview(
            @AuthenticationPrincipal Long customerId,
            @PathVariable Long reviewId
    ) {
        reviewService.deleteReview(customerId, reviewId);
    }


    // ======================================================
    // 5. Edit Review = PatchMapping
    // ======================================================
    @PatchMapping("/{reviewId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void editReview(
            @AuthenticationPrincipal Long customerId,
            @PathVariable Long reviewId,
            @RequestBody ReviewRequestDto requestDto
    ) {
        reviewService.updateReview(
                customerId,
                reviewId,
                requestDto
        );
    }
}