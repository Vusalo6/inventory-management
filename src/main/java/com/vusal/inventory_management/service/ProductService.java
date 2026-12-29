package com.vusal.inventory_management.service;

import com.vusal.inventory_management.Exception.ResourceNotFoundException;
import com.vusal.inventory_management.ProductStatus;
import com.vusal.inventory_management.entity.*;
import com.vusal.inventory_management.mappers.ProductMapper;
import com.vusal.inventory_management.repository.CategoryRepo;
import com.vusal.inventory_management.repository.OrderItemRepo;
import com.vusal.inventory_management.repository.ProductRepo;
import com.vusal.inventory_management.repository.SupplierRepo;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import records.RequestRecords.ProductRequest;
import records.RequestRecords.ProductResponse;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;


@Service
public class ProductService {

   private final ProductRepo productRepo;
   private final CategoryRepo categoryRepo;
   private final SupplierRepo supplierRepo;
   private final ProductMapper productMapper;
   private final OrderItemRepo orderItemRepo;

   public ProductService(ProductRepo productRepo, CategoryRepo categoryRepo,
                         SupplierRepo supplierRepo, ProductMapper productMapper,OrderItemRepo orderItemRepo){

       this.productRepo = productRepo;
       this.categoryRepo = categoryRepo;
       this.supplierRepo= supplierRepo;
       this.productMapper = productMapper;
       this.orderItemRepo =orderItemRepo;
   }

   public Product getProductById(Long id) {
       return productRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product Not Found"));
   }
   public List<ProductResponse> getAllProducts(){
      List<Product> products = productRepo.findAll();
      List<ProductResponse> responses = new ArrayList<>();
      for(Product p : products){
         responses.add(productMapper.toResponse(p));
      }
      return  responses;
   }


   @Transactional
   public Product createProduct(ProductRequest product){

       Category category = categoryRepo.findById(product.categoryId()).
               orElseThrow(()->new ResourceNotFoundException("Wrong category id"));

       Supplier supplier = supplierRepo.findById(product.supplierId()).
               orElseThrow(()->new ResourceNotFoundException("Wrong supplier id"));

      return productRepo.save(productMapper.toEntity(product,category,supplier));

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

   @Transactional
   public ProductResponse updateProduct(Long id, ProductRequest productRequest){
      Product existingProduct =  productRepo.findById(id).
              orElseThrow(()->new ResourceNotFoundException("Product not found"));

     setIfChanged(existingProduct.getName(),productRequest.name(),existingProduct::setName);
     setIfChanged(existingProduct.getStockQuantity(),productRequest.stockQuantity(),existingProduct::setStockQuantity);

     if (isPriceChanged(existingProduct,productRequest)!=true){
         existingProduct.setPrice(productRequest.price());

     }
     if(!isSupplierChanged(existingProduct,productRequest)){
         Supplier supplier =supplierRepo.findById(productRequest.supplierId()).orElseThrow(()->new ResourceNotFoundException("Supplier not found"));
         existingProduct.setSupplier(supplier);

     }
     if (!isCategoryChanged(existingProduct,productRequest)){
         Category category = categoryRepo.findById(productRequest.categoryId()).orElseThrow(()->new ResourceNotFoundException("Category not found"));
         existingProduct.setCategory(category);
     }
     return productMapper.toResponse(existingProduct);

       }

    private static <T> void setIfChanged(T currentVal , T newVal, Consumer<T> setter){
        if (newVal!=null && !Objects.equals(currentVal,newVal)){
            setter.accept(newVal);
        }

    }
    private boolean isPriceChanged(Product currentProduct, ProductRequest newProduct){
        if (currentProduct.getPrice().compareTo(newProduct.price())!=0){
            return false;
        }
        return true;
    }
    private boolean isSupplierChanged(Product product, ProductRequest request){
     if(!Objects.equals(product.getSupplier().getId(),request.supplierId())){
         return false;
     }
     return true;
    }
    private boolean isCategoryChanged(Product product, ProductRequest request){
        if(!Objects.equals(product.getCategory().getId(),request.categoryId())){
            return false;
        }
        return true;
    }


    @Transactional
    public void delete(Long id){
       Product existingProduct = productRepo.findById(id).
               orElseThrow(()->new ResourceNotFoundException("Product not found"));

      if (!orderItemRepo.existsByProduct_id(id)){
          productRepo.delete(existingProduct);
      }
      else {
          existingProduct.setProductStatus(ProductStatus.ARCHIVED);
      }




    }

   }



