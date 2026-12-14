package com.example.admin.service;

import com.example.seller.domain.Seller;
import com.example.store.domain.Store;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


public class SellerAdminService {

    // =====================================================
    // Admin : Pending Seller 신청 목록 조회
    // =====================================================



    // =====================================================
    // Admin : Seller 신청 승인
    // =====================================================
    // 신청 찾기

    // 이미 처리된 신청인지 확인

    // 신청 상태 APPROVED

    // Seller 생성

    // Seller DB 저장

    // SellerApplication 정보로 Store 생성

    // =====================================================
    // Admin : Seller 신청 거절
    // =====================================================





    // =====================================================
    // Admin : 승인된 Seller 전체 조회
    // =====================================================
    @Transactional(readOnly = true)
    public List<Seller> getAllSellers() {
        return sellerRepository.findAll();
    }


    // =====================================================
    // Admin : Seller가 소유한 Store 조회
    // =====================================================
    @Transactional(readOnly = true)
    public Store getStoreBySeller(Seller seller) {
        return
    }



    // =====================================================
    // Admin : 특정 Store의 product 조회
    // =====================================================
    @Transactional(readOnly = true)
    public long getProductCount(Store store) {

        if (store == null) {
            return 0;
        }

        return productRepository
                .countByStore(store);
    }
}