package com.example.product.dto.request;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;


@Getter
@Setter
@NoArgsConstructor
public class ProductCreateRequest {
    private Long productId;
    private Long storeId;
    private String title;
    private String mainCategory;
    private Double averageRating;
    private Integer ratingNumber;
    private BigDecimal price;
    private List<String> images;
    private List<String> description;
}