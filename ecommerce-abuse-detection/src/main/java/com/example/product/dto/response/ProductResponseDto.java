package com.example.product.dto.response;

import com.example.product.domain.Product;
import lombok.Getter;

import java.math.BigDecimal;
import java.util.List;

@Getter
public class ProductResponseDto {
    private final Long itemId;
    private final Long sellerId;

    private final String title;
    private final String mainCategory;

    private final Double averageRating;
    private final Integer ratingNumber;
    private final BigDecimal price;
    private final Long salesCount;
    private final List<String> images;
    private final List<String> description;

    public ProductResponseDto(Product product) {
        this.itemId = product.getItemId();
        this.sellerId = product.getSellerId();

        this.title = product.getTitle();
        this.mainCategory = product.getMainCategory();

        this.averageRating = product.getAverageRating();
        this.ratingNumber = product.getRatingNumber();
        this.price = product.getPrice();
        this.salesCount = product.getSalesCount();

        this.images = product.getImages();
        this.description = product.getDescription();
    }
}