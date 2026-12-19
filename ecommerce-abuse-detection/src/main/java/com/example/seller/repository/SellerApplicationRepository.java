package com.example.seller.repository;

import com.example.seller.domain.SellerApplication;
import com.example.seller.enums.SellerApplicationStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SellerApplicationRepository
        extends JpaRepository<SellerApplication, Long> {

    List<SellerApplication> findByStatus(
            SellerApplicationStatus status
    );
}