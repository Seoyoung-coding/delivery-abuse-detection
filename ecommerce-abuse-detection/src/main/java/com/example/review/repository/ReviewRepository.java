package com.example.review.repository;

import com.example.review.domain.Review;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Long> {
    //findById, save, delete는 자동으로 들어가 있음
    List<Review> findByItemId(Long itemId);
    List<Review> findByCustomerId(Long customerId);
}
