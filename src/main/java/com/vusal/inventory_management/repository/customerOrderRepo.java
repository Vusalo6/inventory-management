package com.vusal.inventory_management.repository;

import com.vusal.inventory_management.OrderStatus;
import com.vusal.inventory_management.entity.CustomerOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface customerOrderRepo extends JpaRepository<CustomerOrder,Long> {
    List<CustomerOrder> findByStatus (OrderStatus status);
    List<CustomerOrder> findOrdersByCustomer_Id(Long customerId);


    List<CustomerOrder> findByCustomer_IdAndStatus(
          Long id,
          OrderStatus status
    );
    Optional<CustomerOrder> findByIdAndCustomer_Id(
            Long orderId,
            Long customerId
    );

    List<CustomerOrder> findByCreatedAtBetween(LocalDateTime from, LocalDateTime to);
}
