package com.example.seller.repository;

import com.example.user.domain.User;
import com.example.seller.domain.Seller;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SellerRepository
        extends JpaRepository<Seller, Long> {

    // 해당 User의 Seller 정보 존재 여부
    boolean existsByUser(User user);

    // User 객체로 Seller 조회
    Optional<Seller> findByUser(User user);

    // userId로 Seller 조회
    Optional<Seller> findByUser_UserId(Long userId);
}