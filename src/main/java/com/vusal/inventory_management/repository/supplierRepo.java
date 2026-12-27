package com.vusal.inventory_management.repository;

import com.vusal.inventory_management.entity.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface supplierRepo extends JpaRepository<Supplier,Long> {
    Optional<Supplier> findByEmailIgnoreCase(String email);
    List<Supplier> findByName(String name);
    Boolean existsByEmailIgnoreCase(String email);
    List<Supplier> findByAddressContainingIgnoreCase(String address);
}
