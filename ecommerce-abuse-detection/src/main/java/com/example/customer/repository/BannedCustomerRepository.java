package com.example.customer.repository;

import org.springframework.data.jpa.repository.JpaRepository;

public interface BannedCustomerRepository extends JpaRepository<BannedCustomer, Long> {
//    Optional<BannedCustomer> existsById(Long id);
}