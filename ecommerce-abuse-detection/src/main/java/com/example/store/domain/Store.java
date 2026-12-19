package com.example.store.domain;

import com.example.seller.domain.Seller;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor
public class Store {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long storeId;

    @OneToOne
    @JoinColumn(
            name = "seller_id",
            nullable = false,
            unique = true
    )
    private Seller seller;

    @Column(nullable = false)
    private String name;
    private String description;
    private String address;
    private String imageUrl;

    public Store(
            Seller seller,
            String name,
            String description,
            String address,
            String imageUrl
    ) {
        this.seller = seller;
        this.name = name;
        this.description = description;
        this.address = address;
        this.imageUrl = imageUrl;
    }

    public void updateImage(String imageUrl) {
        this.imageUrl = imageUrl;
    }
}