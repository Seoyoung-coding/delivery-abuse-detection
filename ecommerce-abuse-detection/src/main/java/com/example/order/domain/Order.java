package com.example.order.domain;

import com.example.order.enums.OrderStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
@Getter
@NoArgsConstructor
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long orderId;

    @Column(nullable = false)
    private Long customerId;

    @Column(nullable = false)
    private Long itemId;

    @Column(nullable = false)
    private Integer quantity;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal totalPrice;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OrderStatus status;

    private LocalDateTime orderedAt;
    private LocalDateTime refundedAt;


    // ======================================================
    // 1. Create Order
    // ======================================================
    public Order(
            Long customerId,
            Long itemId,
            Integer quantity,
            BigDecimal totalPrice
    ) {
        this.customerId = customerId;
        this.itemId = itemId;
        this.quantity = quantity;
        this.totalPrice = totalPrice;
        this.status = OrderStatus.PAID;
        this.orderedAt = LocalDateTime.now();
    }


    // ======================================================
    // 2. Request Refund
    // ======================================================
    public void requestRefund() {

        if (this.status != OrderStatus.PAID) {
            throw new IllegalStateException(
                    "This order cannot be refunded."
            );
        }

        this.status = OrderStatus.REFUND_REQUESTED;
    }


    // ======================================================
    // 3. Complete Refund
    // ======================================================
    public void completeRefund() {

        if (this.status != OrderStatus.REFUND_REQUESTED) {
            throw new IllegalStateException(
                    "No refund request exists."
            );
        }

        this.status = OrderStatus.REFUNDED;
        this.refundedAt = LocalDateTime.now();
    }
}