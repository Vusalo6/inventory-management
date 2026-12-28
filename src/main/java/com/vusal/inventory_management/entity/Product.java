package com.vusal.inventory_management.entity;
import com.vusal.inventory_management.ProductStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
@Table
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Product {

    @Column(length = 15,nullable = false)
    @NotBlank
    private String name;

    @Column
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Long id;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private ProductStatus productStatus = ProductStatus.ACTIVE;

    @Column(nullable = false,precision = 12,scale = 2)
    @NotNull
    @DecimalMin("0.00")
    private BigDecimal price;

    @Column(nullable = false)
    @PositiveOrZero
    @NotNull
    private Integer stockQuantity;

    //Category product relationship
    @ManyToOne(optional = false,fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id",nullable = false)
    @NotNull
    private Category category;

    //Supplier product relationship
    @ManyToOne(optional = false,fetch = FetchType.LAZY)
    @JoinColumn(name = "supplier_id",nullable = false)
    @NotNull
    private Supplier supplier;

    //OrderItem - product relationship
    @OneToMany(mappedBy = "product")
    private List<OrderItem> items=new ArrayList<>();
}
    //Product customerOrder relationship
//    @ManyToOne
//    @JoinColumn(name ="orderId")
//    CustomerOrder customerOrder;



