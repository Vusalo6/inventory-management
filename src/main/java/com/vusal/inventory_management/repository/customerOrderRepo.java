package com.vusal.inventory_management.repository;

import com.vusal.inventory_management.entity.CustomerOrder;
import org.springframework.data.jpa.repository.JpaRepository;

public interface customerOrderRepo extends JpaRepository<CustomerOrder,Long> {
}
