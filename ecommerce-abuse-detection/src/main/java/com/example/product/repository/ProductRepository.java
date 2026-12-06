package com.example.product.repository;

import com.example.product.domain.Product;
import com.example.store.domain.Store;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository
        extends JpaRepository<Product, Long> {

    List<Product> findByStore(Store store);
    long countByStore(Store store);
}