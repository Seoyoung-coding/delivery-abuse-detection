package com.example.review.dto.request;

import lombok.Getter;

@Getter
public class ReviewRequestDto {
        private Long customerId;
        private Long itemId;
        private Double rating;
        private String text;
}
