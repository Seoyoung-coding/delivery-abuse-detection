package com.example.order.service;

import com.example.order.domain.Order;
import com.example.order.dto.request.OrderRequestDto;
import com.example.order.dto.response.OrderResponseDto;
import com.example.order.repository.OrderRepository;

import com.example.product.domain.Product;
import com.example.product.repository.ProductRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.access.AccessDeniedException;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    // ======================================================
    // 1. Customer : Purchase Product
    // ======================================================
    @Transactional
    public void createOrder(
            Long customerId,
            OrderRequestDto request
    ) {

        validateCustomer(customerId);

        // Find Product
        Product product = productRepository
                .findById(request.getItemId())
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Product does not exist."
                        )
                );

        // Validate Quantity
        if (request.getQuantity() == null ||
                request.getQuantity() <= 0) {

            throw new IllegalArgumentException(
                    "Invalid quantity."
            );
        }

        // Calculate Total Price
        BigDecimal totalPrice = product.getPrice()
                .multiply(BigDecimal.valueOf(request.getQuantity()));

        // Create Order
        Order order = new Order(
                customerId,
                request.getItemId(),
                request.getQuantity(),
                totalPrice
        );

        orderRepository.save(order);
    }


    // ======================================================
    // 2. Customer : Request Refund
    // ======================================================
    @Transactional
    public void requestRefund(Long customerId, Long orderId) {
        Order order = findOrderById(orderId);
        validateOrderOwner(order, customerId);
        order.requestRefund();
    }


    // ======================================================
    // 3. Admin : Complete Refund
    // ======================================================
    @Transactional
    public void completeRefund(Long orderId) {
        Order order = findOrderById(orderId);
        order.completeRefund();
    }


    // ======================================================
    // 4. Customer : View My Orders
    // ======================================================
    @Transactional(readOnly = true)
    public List<OrderResponseDto> getMyOrders(Long customerId) {

        validateCustomer(customerId);
        List<Order> orders =
                orderRepository.findByCustomerId(customerId);

        return orders.stream()
                .map(OrderResponseDto::new)
                .toList();
    }


    // ======================================================
    // 5. Helper Method : Find Order
    // ======================================================
    private Order findOrderById(Long orderId) {

        return orderRepository.findById(orderId)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Order does not exist."
                        )
                );
    }


    // ======================================================
    // 6. Helper Method : Verify Order Ownership
    // ======================================================
    private void validateOrderOwner(
            Order order,
            Long customerId
    ) {

        if (customerId == null ||
                !customerId.equals(order.getCustomerId())) {

            throw new AccessDeniedException(
                    "This is not your order."
            );
        }
    }


    // ======================================================
    // 7. Helper Method : Check Authenticated Customer
    // ======================================================
    private void validateCustomer(Long customerId) {

        if (customerId == null) {
            throw new AccessDeniedException(
                    "Authentication is required."
            );
        }
    }
}