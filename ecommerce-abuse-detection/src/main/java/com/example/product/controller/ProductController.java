package com.example.product.controller;

import com.example.product.dto.request.ProductRequestDto;
import com.example.product.dto.response.ProductResponseDto;
import com.example.product.service.ProductService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.http.HttpStatus;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    // ======================================================
    // 1. Seller : Product Registration
    // ======================================================
    @PostMapping
    public ResponseEntity<String> createProduct(
            @AuthenticationPrincipal Long userId,
            @RequestBody ProductRequestDto request
    ) {
        productService.createProduct(userId, request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body("Product registered successfully.");
    }


    // ======================================================
    // 2. Public : View Products in a Store
    // ======================================================
    @GetMapping("/store/{storeId}")
    public ResponseEntity<List<ProductResponseDto>> getStoreProducts(
            @PathVariable Long storeId
    ) {

        List<ProductResponseDto> products =
                productService.getStoreProducts(storeId);

        return ResponseEntity.ok(products);
    }


    // ======================================================
    // 3. Public : View Individual Product Details
    // ======================================================
    @GetMapping("/{itemId}")
    public ResponseEntity<ProductResponseDto> getProduct(
            @PathVariable Long itemId
    ) {

        ProductResponseDto product =
                productService.getProduct(itemId);

        return ResponseEntity.ok(product);
    }
}