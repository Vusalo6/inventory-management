package com.vusal.inventory_management.service;

import com.vusal.inventory_management.Exception.ResourceNotFoundException;
import com.vusal.inventory_management.ProductStatus;
import com.vusal.inventory_management.entity.Product;
import com.vusal.inventory_management.repository.ProductRepo;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class ProductService {

   private final ProductRepo productRepo;

   public ProductService(ProductRepo productRepo){
       this.productRepo = productRepo;
   }

   public Product getProductById(Long id) {
       return productRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product Not Found"));
   }
   public List<Product> getAllProducts(){
      return  productRepo.findAll();
   }
   public Product saveProduct(Product product){
      return productRepo.save(product);

   }
   @Transactional
   public void activateProduct(Long id){
       Product product = productRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Resource Not Found"));
       product.setProductStatus(ProductStatus.ACTIVE);


   }
   @Transactional
   public void archiveProduct(Long id){
       Product product = productRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Resource Not Found"));
       product.setProductStatus(ProductStatus.ARCHIVED);
   }


}
