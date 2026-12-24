package com.example.admin.service;

import com.example.admin.dto.response.SellerAdminApplicationResponse;
import com.example.admin.dto.response.SellerAdminResponse;
import com.example.admin.repository.SellerApplicationRepository;
import com.example.seller.domain.Seller;
import com.example.seller.domain.SellerApplication;
import com.example.seller.enums.SellerApplicationStatus;
import com.example.seller.repository.SellerRepository;
import com.example.store.domain.Store;
import com.example.store.repository.StoreRepository;
import com.example.user.domain.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Service
@RequiredArgsConstructor
public class SellerAdminService {

    private final SellerApplicationRepository sellerApplicationRepository;
    private final SellerRepository sellerRepository;
    private final StoreRepository storeRepository;

    // =============================================================================
    // Seller Admin 1: Seller Application Management
    // =============================================================================
    public List<SellerAdminApplicationResponse> getPendingApplications() {

        return sellerApplicationRepository
                .findByStatus(SellerApplicationStatus.PENDING)
                .stream()
                .map(SellerAdminApplicationResponse::new)
                .toList();
    }

    //======================================
    // 1. reject
    // =====================================
    @Transactional
    public void reject(Long applicationId) {

        SellerApplication application = sellerApplicationRepository
                .findById(applicationId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Application not found")
                );

        application.checkStatus();
        application.reject();
    }

    //======================================
    // 2. approve
    // =====================================
    @Transactional
    public void approve(Long applicationId) {

        SellerApplication application = sellerApplicationRepository
                .findById(applicationId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Application not found")
                );

        application.checkStatus();
        User user = application.getUser();

        Seller seller = sellerRepository.save(new Seller(user));
        Store store = new Store(
                seller,
                application.getStoreName(),
                application.getDescription(),
                application.getAddress(),
                null
        );
        storeRepository.save(store);

        user.promoteToSeller();
        application.approve();
    }

    // =============================================================================
    // Seller Admin 2: Seller Management
    // =============================================================================
    // ban, soft delete, hard delete

    @Transactional
    public List<SellerAdminResponse> getAllSellers() {
        return sellerRepository.findAll()
                .stream()
                .map(SellerAdminResponse::new)
                .toList();
    }

    // suspend = false -> true
    @Transactional
    public void suspendSeller(Long sellerId) {
        Seller seller = sellerRepository.findById(sellerId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Seller not found")
                );

        seller.suspend();
    }

    // =============================================================================
    // Seller Admin 3: statistics dashboard
    // =============================================================================
    // 판매량, 판매 전체 가격, 뭐가 잘팔리고있는지 등 r시각화
}