package com.example.admin.controller;

import com.example.admin.dto.response.AdminSellerApplicationResponse;
import com.example.admin.service.SellerAdminService;
import com.example.seller.domain.Seller;
import com.example.store.domain.Store;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;


@RestController
@RequestMapping("/api/admin/sellers")
@RequiredArgsConstructor
public class SellerAdminController {

    private final SellerAdminService sellerAdminService;


    // =====================================================
    // Admin : 실제 Seller 전체 조회
    // GET /api/admin/sellers
    // =====================================================
    @GetMapping
    public ResponseEntity<List<Map<String, Object>>> getSellers() {

        List<Map<String, Object>> sellers =
                sellerAdminService
                        .getAllSellers()
                        .stream()
                        .map(this::toResponse)
                        .toList();

        return ResponseEntity.ok(
                sellers
        );
    }


    // =====================================================
    // Seller -> Admin Seller 관리 화면용 데이터
    // =====================================================
    private Map<String, Object> toResponse(
            Seller seller
    ) {

        Map<String, Object> response =
                new LinkedHashMap<>();


        // Seller가 소유한 Store 조회
        Store store =
                sellerAdminService
                        .getStoreBySeller(
                                seller
                        );


        // Store에 등록된 실제 Product 개수
        long productCount =
                sellerAdminService
                        .getProductCount(
                                store
                        );


        // Seller ID
        response.put(
                "sellerId",
                seller.getSellerId()
        );


        // Seller와 연결된 Customer ID
        response.put(
                "customerId",
                seller.getCustomer().getCustomerId()
        );


        // 가입 Email
        response.put(
                "email",
                seller.getCustomer().getUserEmail()
        );


        // 실제 Store 이름
        response.put(
                "storeName",
                store != null
                        ? store.getName()
                        : "No Store"
        );


        // 실제 Store에 등록된 Product 개수
        response.put(
                "feeds",
                productCount
        );


        return response;
    }



    // =========================
    // 1. 대기 중 Seller 신청 조회
    // =========================

    @GetMapping("/pending")
    public ResponseEntity<List<AdminSellerApplicationResponse>>
    getPendingApplications() {

        List<AdminSellerApplicationResponse> applications =
                adminSellerApplicationService.getPendingApplications();

        return ResponseEntity.ok(applications);
    }


    // =========================
    // 2. Seller 신청 승인
    // =========================

    @PatchMapping("/{applicationId}/approve")
    public ResponseEntity<Void> approve(
            @PathVariable Long applicationId
    ) {

        adminSellerApplicationService.approve(applicationId);

        return ResponseEntity.ok().build();
    }

    // =========================
    // 3. Seller 신청 거절
    // =========================

    @PatchMapping("/{applicationId}/reject")
    public ResponseEntity<Void> reject(
            @PathVariable Long applicationId
    ) {

        adminSellerApplicationService.reject(applicationId);

        return ResponseEntity.ok().build();
    }
}
}