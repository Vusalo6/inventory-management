package com.vusal.inventory_management.repository;

import com.vusal.inventory_management.entity.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;

public interface supplierRepo extends JpaRepository<Supplier,Long> {
}
