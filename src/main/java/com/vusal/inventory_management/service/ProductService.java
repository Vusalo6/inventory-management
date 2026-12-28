package com.vusal.inventory_management.service;

import com.vusal.inventory_management.Exception.ResourceNotFoundException;
import com.vusal.inventory_management.ProductStatus;
import com.vusal.inventory_management.entity.Category;
import com.vusal.inventory_management.entity.Product;
import com.vusal.inventory_management.entity.Supplier;
import com.vusal.inventory_management.mappers.ProductMapper;
import com.vusal.inventory_management.repository.CategoryRepo;
import com.vusal.inventory_management.repository.ProductRepo;
import com.vusal.inventory_management.repository.SupplierRepo;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import records.RequestRecords.ProductRequest;

import java.util.List;


@Service
public class ProductService {

   private final ProductRepo productRepo;
   private final CategoryRepo categoryRepo;
   private final SupplierRepo supplierRepo;
   private final ProductMapper productMapper;

   public ProductService(ProductRepo productRepo, CategoryRepo categoryRepo,
                         SupplierRepo supplierRepo, ProductMapper productMapper){

       this.productRepo = productRepo;
       this.categoryRepo = categoryRepo;
       this.supplierRepo= supplierRepo;
       this.productMapper = productMapper;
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
   public Product createProduct(ProductRequest product){

       Category category = categoryRepo.findById(product.categoryId()).
               orElseThrow(()->new ResourceNotFoundException("Wrong category id"));

       Supplier supplier = supplierRepo.findById(product.supplierId()).
               orElseThrow(()->new ResourceNotFoundException("Wrong supplier id"));




      return productRepo.save(productMapper.toEntity(product,category,supplier));




//       if(categoryRepo.findById(product.categoryId())==null){
//           throw new ResourceNotFoundException("Wrong category id");
//       } else if (supplierRepo.findById(product.supplierId())==null) {
//           throw new ResourceNotFoundException("Wrong supplier id");
//
//       }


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
