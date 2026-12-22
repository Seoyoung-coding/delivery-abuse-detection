package com.example.customer.repository;

import com.example.customer.domain.Customer;
import com.example.user.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CustomerRepository
        extends JpaRepository<Customer, Long> {

    // User로 고객 조회
    Optional<Customer> findByUser(User user);

    // 활성 고객 조회
    Optional<Customer> findByUserAndActiveTrue(User user);

    // 전체 활성 고객 수 조회
    long countByActiveTrue();
}
