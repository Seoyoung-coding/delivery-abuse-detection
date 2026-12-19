package com.example.seller.service;

import com.example.seller.domain.SellerApplication;
import com.example.seller.dto.request.SellerApplicationRequest;
import com.example.seller.enums.SellerApplicationStatus;
import com.example.admin.repository.SellerApplicationRepository;
import com.example.seller.repository.SellerRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import com.example.user.domain.User;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SellerApplicationService {

    private final SellerApplicationRepository sellerApplicationRepository;
    private final SellerRepository sellerRepository;

    @Transactional
    public SellerApplication apply(
            User user,
            SellerApplicationRequest request
    ) {
        if (sellerRepository.existsByUser(user)) {
            throw new IllegalStateException("Already a seller.");
        }

        if (sellerApplicationRepository.existsByUserAndStatus(
                user, SellerApplicationStatus.PENDING)) {
            throw new IllegalStateException("Application already pending.");
        }

        SellerApplication application = new SellerApplication(
                user,
                request.getStoreName(),
                request.getDescription(),
                request.getAddress()
        );

        return sellerApplicationRepository.save(application);
    }
}