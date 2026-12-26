package com.vusal.inventory_management.repository;

import com.vusal.inventory_management.entity.Category;
import com.vusal.inventory_management.entity.Product;
import com.vusal.inventory_management.entity.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface productRepo extends JpaRepository<Product,Long> {
    List<Product> findProductByName(String name);
    List<Product> findByPriceGreaterThan(BigDecimal price);
    List<Product> findByPriceLessThan(BigDecimal price);
    List<Product> findBySupplier(Supplier supplier);
    List<Product> findByCategory(Category category);
    List<Product> findByCategory_NameStartingWith(String prefix);
    List<Product> findByStockQuantityLessThan(Integer quantity);
    List<Product> findByCategory_Id(Long id);
    List<Product> findBySupplier_Id(Long id);
    List<Product> findByPriceBetween(BigDecimal from,BigDecimal to);
    List<Product> findByNameContainingIgnoreCase(String keyword);
    List<Product> findByStockQuantityIs(Integer quantity);
    @Query("""
       SELECT p
       FROM Product p
       WHERE p.category.name = :name
       AND p.stockQuantity > :stockQuantity
       """)
    List<Product> findProductsByCategoryNameAndStockQuantity(
            @Param("name") String name,
            @Param("stockQuantity") Integer stockQuantity
    );
    @Query("""
     SELECT p
     FROM Product p
     WHERE p.price>:price
     AND p.stockQuantity>:stockQuantity
""")
    List<Product> findProductGreaterThanPriceAndQuantity(
            @Param("price")BigDecimal price,
            @Param("stockQuantity") Integer stockQuantity
    );
    @Query("""
     SELECT p
     FROM Product p
     WHERE p.supplier.email=:email
""")
    List<Product> findProductBySupplier_email(
            @Param("email") String email
    );



}
