package ServiceTests;

import com.vusal.inventory_management.Exception.ResourceNotFoundException;
import com.vusal.inventory_management.ProductStatus;
import com.vusal.inventory_management.entity.Category;
import com.vusal.inventory_management.entity.Product;
import com.vusal.inventory_management.entity.Supplier;
import com.vusal.inventory_management.mappers.ProductMapper;
import com.vusal.inventory_management.repository.CategoryRepo;
import com.vusal.inventory_management.repository.ProductRepo;
import com.vusal.inventory_management.repository.SupplierRepo;
import com.vusal.inventory_management.service.ProductService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import records.RequestRecords.ProductRequest;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {
    @Mock
    CategoryRepo categoryRepo;

    @Mock
    SupplierRepo supplierRepo;

    @Mock
    ProductRepo productRepo;
    @Mock
    ProductMapper mapper;

    @InjectMocks
    ProductService productService;


   @Test
   void getProductById(){
       //Arrange
       Product product = new Product();
       product.setId(1L);
       when(productRepo.findById(1L)).thenReturn(Optional.of(product));

       //Assert
       assertEquals(productService.getProductById(1L),product);
   }
   @Test
    void getProductByFalseId()  {
       //Arrange
       Product product = new Product();
       product.setId(1L);

       when(productRepo.findById(2l)).thenReturn(Optional.empty());

      //Act and Assert
       Exception exception = assertThrows(
               ResourceNotFoundException.class,
               ()->productService.getProductById(2L));

       assertEquals("Product Not Found", exception.getMessage());
   }
  @Test
    void createProduct(){
       //Arrange
       ProductRequest productRequest = new ProductRequest("Toy",1L,1L,BigDecimal.valueOf(100),100);


       Category category  = new Category();
       category.setId(1L);

       Supplier supplier = new Supplier();
       supplier.setId(1L);



       when(categoryRepo.findById(productRequest.categoryId())).thenReturn(Optional.of(category));
       when(supplierRepo.findById(productRequest.supplierId())).thenReturn(Optional.of(supplier));
       Product product=  new Product();
       product.setCategory(category);
       product.setSupplier(supplier);
       product.setId(1L);
       when(mapper.toEntity(productRequest,category,supplier)).thenReturn(product);
       when(productRepo.save(product)).thenReturn(product);


       ArgumentCaptor<Product> captor = ArgumentCaptor.forClass(Product.class);

       //ACT
      productService.createProduct(productRequest);

      verify(productRepo).save(captor.capture());
      assertSame(captor.getValue(),product);
      assertEquals(captor.getValue().getId(),product.getId());
  }
  @Test
    void createProductSupplierNotFound(){

       Category category = new Category();
       category.setId(1L);
       Supplier supplier = new Supplier();
       supplier.setId(1L);
       ProductRequest productRequest = new ProductRequest("Toy",1L,2L,BigDecimal.valueOf(100),100);

       when(categoryRepo.findById(productRequest.categoryId())).thenReturn(Optional.of(category));
       when(supplierRepo.findById(2L)).thenReturn(Optional.empty());
       Exception exception = assertThrows(ResourceNotFoundException.class,()->productService.createProduct(productRequest));
       assertEquals(exception.getMessage(),"Wrong supplier id");
      verify(productRepo, never()).save(any(Product.class));


  }




}
