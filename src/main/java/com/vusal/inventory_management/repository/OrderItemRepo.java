package com.vusal.inventory_management.repository;

import com.vusal.inventory_management.entity.OrderItem;
import org.hibernate.query.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface OrderItemRepo extends JpaRepository<OrderItem,Long>{

    boolean existsByProduct_id(Long id);

}
