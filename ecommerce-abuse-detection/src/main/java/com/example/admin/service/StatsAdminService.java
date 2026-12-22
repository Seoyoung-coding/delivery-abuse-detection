package com.example.admin.service;

import com.example.seller.repository.SellerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StatsAdminService {

    private final SellerRepository sellerRepository;

    public long getTotalSellerCount() {
        return sellerRepository.count();
    }
}