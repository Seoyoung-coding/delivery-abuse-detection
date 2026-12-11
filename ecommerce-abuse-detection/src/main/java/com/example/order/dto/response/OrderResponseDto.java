package com.example.order.dto.response;

import com.example.order.domain.Order;
import com.example.order.enums.OrderStatus;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
public class OrderResponseDto {

    private final Long orderId;
    private final Long itemId;
    private final Integer quantity;
    private final BigDecimal totalPrice;
    private final OrderStatus status;
    private final LocalDateTime orderedAt;
    private final LocalDateTime refundedAt;


    // ======================================================
    // 1. Convert Order Entity to Response DTO
    // ======================================================
    public OrderResponseDto(Order order) {

        this.orderId = order.getOrderId();
        this.itemId = order.getItemId();
        this.quantity = order.getQuantity();
        this.totalPrice = order.getTotalPrice();
        this.status = order.getStatus();
        this.orderedAt = order.getOrderedAt();
        this.refundedAt = order.getRefundedAt();
    }
}