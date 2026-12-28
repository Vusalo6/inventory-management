package com.vusal.inventory_management.mappers;

import com.vusal.inventory_management.ProductStatus;
import com.vusal.inventory_management.entity.Category;
import com.vusal.inventory_management.entity.Product;
import com.vusal.inventory_management.entity.Supplier;
import org.springframework.stereotype.Component;
import records.RequestRecords.ProductRequest;
import records.RequestRecords.ProductResponse;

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

   public ProductRequest toRequest(Product product){
       ProductRequest productRequest = new ProductRequest(product.getName(), product.getCategory().getId(),
               product.getSupplier().getId(),
               product.getPrice(), product.getStockQuantity());
       return productRequest;
   }

   public void updateEntityFromRequest(Product existingProduct, ProductRequest requestedProduct,Supplier supplier,Category category){
       existingProduct.setSupplier(supplier);
       existingProduct.setCategory(category);
       existingProduct.setPrice(requestedProduct.price());
       existingProduct.setStockQuantity(requestedProduct.stockQuantity());
       existingProduct.setName(requestedProduct.name());
   }
    public ProductResponse toResponse(Product product) {

        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getPrice(),
                product.getStockQuantity(),
                product.getProductStatus(),

                product.getCategory().getId(),
                product.getCategory().getName(),

                product.getSupplier().getId(),
                product.getSupplier().getName()
        );
    }




}
