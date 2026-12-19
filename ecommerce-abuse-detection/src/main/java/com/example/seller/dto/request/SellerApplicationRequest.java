package com.example.seller.dto.request;

import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class SellerApplicationRequest {
    private String storeName;
    private String description;
    private String address;
}