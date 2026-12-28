package com.vusal.inventory_management.mappers;

import com.vusal.inventory_management.ProductStatus;
import com.vusal.inventory_management.entity.Category;
import com.vusal.inventory_management.entity.Product;
import com.vusal.inventory_management.entity.Supplier;
import org.springframework.stereotype.Component;
import records.RequestRecords.ProductRequest;
@Component
public class ProductMapper {


   public Product toEntity(ProductRequest request, Category category, Supplier supplier) {
       Product product = new Product();
       product.setSupplier(supplier);
       product.setCategory(category);
       product.setProductStatus(ProductStatus.ACTIVE);
       product.setName(request.name());
       product.setPrice(request.price());
       product.setStockQuantity(request.stockQuantity());
       return product;
   }



}
