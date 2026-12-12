package com.example.order.controller;

import com.example.order.dto.request.OrderRequestDto;
import com.example.order.dto.response.OrderResponseDto;
import com.example.order.service.OrderService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequiredArgsConstructor
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;


    // ======================================================
    // 1. Customer : Purchase Product
    // ======================================================
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public String createOrder(
            @AuthenticationPrincipal Long customerId,
            @RequestBody OrderRequestDto request
    ) {
        orderService.createOrder(customerId, request);

        return "Purchase completed.";
    }


    // ======================================================
    // 2. Customer : Request Refund
    // ======================================================
    @PatchMapping("/{orderId}/refund")
    @ResponseStatus(HttpStatus.OK)
    public String requestRefund(
            @AuthenticationPrincipal Long customerId,
            @PathVariable Long orderId
    ) {
        orderService.requestRefund(customerId, orderId);

        return "Refund requested.";
    }


    // ======================================================
    // 3. Admin : Complete Refund
    // ======================================================
    @PatchMapping("/{orderId}/refund/complete")
    @ResponseStatus(HttpStatus.OK)
    public String completeRefund(
            @PathVariable Long orderId
    ) {
        orderService.completeRefund(orderId);
        return "Refund completed.";
    }


    // ======================================================
    // 4. Customer : View My Orders
    // ======================================================
    @GetMapping("/my")
    @ResponseStatus(HttpStatus.OK)
    public List<OrderResponseDto> getMyOrders(
            @AuthenticationPrincipal Long customerId
    ) {
        return orderService.getMyOrders(customerId);
    }
}