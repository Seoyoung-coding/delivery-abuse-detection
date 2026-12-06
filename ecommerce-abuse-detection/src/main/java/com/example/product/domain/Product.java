package com.example.product.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;


@Entity
@Getter
@NoArgsConstructor
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long itemId;

    @Column(nullable = false, length = 500)
    private String title;

    @Column(nullable = false)
    private String mainCategory;

    private Double averageRating;

    private Integer ratingNumber;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal price;

    @ElementCollection
    @Column(length = 2048)
    private List<String> images = new ArrayList<>();

    @ElementCollection // list, set 같은 묶음 데이터를 db에 넣어줌
    @Column(columnDefinition = "TEXT") // Text 타입은 아주 긴글을 넣어줌
    private List<String> description = new ArrayList<>();

    @Column(nullable = false)
    private Long salesCount = 0L;

    @Column(nullable = false)
    private Long sellerId;

    // ====================================================
    // Create Product
    // ====================================================

    public Product(
            Long sellerId,
            String title,
            String mainCategory,
            Double averageRating,
            Integer ratingNumber,
            BigDecimal price,
            List<String> images,
            List<String> description,
    ) {
        this.sellerId = sellerId;
        this.title = title;
        this.mainCategory = mainCategory;
        this.averageRating = averageRating;
        this.ratingNumber = ratingNumber;
        this.price = price;

        this.images = images == null
                ? new ArrayList<>() : new ArrayList<>(images);

        this.description = description == null
                ? new ArrayList<>() : new ArrayList<>(description);
    }
}