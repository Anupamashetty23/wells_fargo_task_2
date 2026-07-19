package com.wellsfargo.counselor.repository;

import com.wellsfargo.counselor.entity.customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepository extends JpaRepository<customer, Long> {
    // You can add custom query methods here if needed
}
