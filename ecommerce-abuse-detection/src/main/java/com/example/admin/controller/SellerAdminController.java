package com.example.admin.controller;

import com.example.admin.dto.response.SellerAdminApplicationResponse;
import com.example.admin.dto.response.SellerAdminResponse;
import com.example.admin.service.SellerAdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/sellers")
@RequiredArgsConstructor
public class SellerAdminController {

    private final SellerAdminService sellerAdminService;

    // 1. Get pending applications
    @GetMapping("/pending")
    public ResponseEntity<List<SellerAdminApplicationResponse>>
    getPendingApplications() {

        return ResponseEntity.ok(
                sellerAdminService.getPendingApplications()
        );
    }

    // 2. Approve application
    @PatchMapping("/{applicationId}/approve")
    public ResponseEntity<Void> approve(
            @PathVariable Long applicationId
    ) {
        sellerAdminService.approve(applicationId);

        return ResponseEntity.noContent().build();
    }

    // 3. Reject application
    @PatchMapping("/{applicationId}/reject")
    public ResponseEntity<Void> reject(
            @PathVariable Long applicationId
    ) {
        sellerAdminService.reject(applicationId);

        return ResponseEntity.noContent().build();
    }

    // 판매자 조회
    @GetMapping
    public ResponseEntity<List<SellerAdminResponse>> getAllSellers() {
        return ResponseEntity.ok(
                sellerAdminService.getAllSellers()
        );
    }
}