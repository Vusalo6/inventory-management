package com.vusal.inventory_management.repository;

import com.vusal.inventory_management.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CategoryRepo extends JpaRepository<Category,Long> {
    Optional<Category> findCategoryByName(String name);
    List<Category> findByNameStartsWithIgnoreCase(String name);
    Boolean existsByName(String name);





}
