package com.vusal.inventory_management.repository;

import com.vusal.inventory_management.entity.Customer;
import com.vusal.inventory_management.entity.CustomerOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface customerRepo extends JpaRepository<Customer,Long> {
    Optional<Customer> findCustomerByEmail(String email);
    Optional<Customer> findCustomerByNumber(String number);
    List<Customer> findCustomerByNameAndSurname(String name,String surname);
    List<Customer> findByNameStartingWithIgnoreCase(String character);
    Boolean existsByEmail(String email);





}
