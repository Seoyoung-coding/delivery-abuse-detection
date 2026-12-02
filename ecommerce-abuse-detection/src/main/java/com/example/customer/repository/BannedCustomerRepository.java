package com.example.customer.repository;

import com.example.customer.domain.BannedCustomer;
import com.example.customer.domain.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BannedCustomerRepository extends JpaRepository<BannedCustomer, Long> {
//    Optional<BannedCustomer> existsById(Long id);
}