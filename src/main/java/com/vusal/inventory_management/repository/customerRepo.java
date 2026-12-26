package com.vusal.inventory_management.repository;

import com.vusal.inventory_management.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface customerRepo extends JpaRepository<Customer,Long> {
}
