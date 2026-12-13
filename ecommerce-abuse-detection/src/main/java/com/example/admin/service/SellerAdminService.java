package com.example.admin.service;

import com.example.admin.dto.response.AdminSellerApplicationResponse;
import com.example.product.repository.ProductRepository;
import com.example.seller.domain.Seller;
import com.example.seller.domain.SellerApplication;
import com.example.seller.enums.SellerApplicationStatus;
import com.example.seller.repository.SellerRepository;
import com.example.store.domain.Store;
import com.example.store.repository.StoreRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public class SellerAdminService {


    // =====================================================
    // Admin : 승인된 Seller 전체 조회
    // =====================================================
    @org.springframework.transaction.annotation.Transactional(readOnly = true)
    public List<Seller> getAllSellers() {

        return sellerRepository.findAll();
    }


    // =====================================================
    // Admin : Seller가 소유한 Store 조회
    // =====================================================
    @org.springframework.transaction.annotation.Transactional(readOnly = true)
    public Store getStoreBySeller(
            Seller seller
    ) {

        return storeRepository
                .findBySeller(seller)
                .orElse(null);
    }

    // =====================================================
    // Admin : 특정 Store의 등록 상품 개수
    // =====================================================
    @Transactional(readOnly = true)
    public long getProductCount(
            Store store
    ) {

        if (store == null) {
            return 0;
        }

        return productRepository
                .countByStore(store);
    }
}
//
//    // =====================================================
//    // Admin : Pending Seller 신청 목록 조회
//    // =====================================================
//    public List<AdminSellerApplicationResponse> getPendingApplications() {
//
//        List<SellerApplication> applications =
//                sellerApplicationRepository.findByStatus(
//                        SellerApplicationStatus.PENDING
//                );
//
//
//        return applications
//                .stream()
//                .map(AdminSellerApplicationResponse::new)
//                .toList();
//    }
//
//
//    // =====================================================
//// Admin : Seller 신청 승인
//// =====================================================
//    @Transactional
//    public void approve(Long applicationId) {
//
//        // 1. 신청 찾기
//        SellerApplication application =
//                sellerApplicationRepository
//                        .findById(applicationId)
//                        .orElseThrow(
//                                () -> new IllegalArgumentException(
//                                        "Seller 신청을 찾을 수 없습니다."
//                                )
//                        );
//
//
//        // 2. 이미 처리된 신청인지 확인
//        if (
//                application.getStatus()
//                        != SellerApplicationStatus.PENDING
//        ) {
//
//            throw new RuntimeException(
//                    "Already processed application"
//            );
//        }
//
//
//        // 3. 신청 상태 APPROVED
//        application.approve();
//
//
//        // 4. Seller 생성
//        Seller seller =
//                new Seller(
//                        application.getCustomer()
//                );
//
//
//        // 5. Seller DB 저장
//        sellerRepository.save(
//                seller
//        );
//
//
//        // 6. SellerApplication 정보로 Store 생성
//        Store store =
//                new Store(
//                        seller,
//                        application.getStoreName(),
//                        application.getDescription(),
//                        application.getAddress()
//                );
//
//
//        // 7. Store DB 저장
//        storeRepository.save(
//                store
//        );
//
//
//        // 8. 기존 Customer Support가 열려 있다면
//        // Seller 승격과 동시에 자동 종료
//        chatService
//                .autoCloseCustomerSupportOnSellerApproval(
//                        application.getCustomer()
//                );
//    }
//
//
//    // =====================================================
//    // Admin : Seller 신청 거절
//    // =====================================================
//    @Transactional
//    public void reject(Long applicationId) {
//
//        // 1. 신청 찾기
//        SellerApplication application =
//                sellerApplicationRepository
//                        .findById(applicationId)
//                        .orElseThrow(
//                                () -> new RuntimeException(
//                                        "Seller application not found"
//                                )
//                        );
//
//
//        // 2. 이미 처리된 신청인지 확인
//        if (
//                application.getStatus()
//                        != SellerApplicationStatus.PENDING
//        ) {
//
//            throw new RuntimeException(
//                    "Already processed application"
//            );
//        }
//
//
//        // 3. 신청 거절
//        application.reject();
//    }
//}
//
