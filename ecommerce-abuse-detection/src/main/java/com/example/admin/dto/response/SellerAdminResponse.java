package com.example.admin.dto.response;

import com.example.seller.domain.Seller;
import lombok.Getter;

@Getter
public class SellerAdminResponse { // seller를 그대로 반환하지 않게 하기 위해 dto에 넣어서 반환

    private final Long sellerId;
    private final Long userId;
    private final String email;
    private final boolean suspended;

//    jason: {
//        "sellerId": 10,
//            "userId": 3,
//            "email": "seller@example.com",
//            "suspended": false
//    }


    public SellerAdminResponse(Seller seller) { // Lombok이 getSellerId(), getUserId(), getEmail(), isSuspended() 메서드를 자동으로 만
        this.sellerId = seller.getSellerId();
        this.userId = seller.getUser().getUserId();
        this.email = seller.getUser().getEmail();
        this.suspended = seller.isSuspended();
    }
}