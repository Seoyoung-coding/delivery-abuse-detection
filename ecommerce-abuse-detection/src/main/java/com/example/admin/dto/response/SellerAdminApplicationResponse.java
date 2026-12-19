package com.example.admin.dto.response;

import com.example.seller.domain.SellerApplication;
import com.example.seller.enums.SellerApplicationStatus;
import lombok.Getter;

@Getter
public class SellerAdminApplicationResponse {

    private final Long applicationId;
    private final String storeName;
    private final String description;
    private final String address;
    private final String customerEmail;
    private final SellerApplicationStatus status;

    public SellerAdminApplicationResponse(
            SellerApplication application
    ) {
        this.applicationId = application.getApplicationId();
        this.storeName = application.getStoreName();
        this.description = application.getDescription();
        this.address = application.getAddress();
        this.customerEmail =
                application.getUser().getEmail();
        this.status = application.getStatus();
    }
}