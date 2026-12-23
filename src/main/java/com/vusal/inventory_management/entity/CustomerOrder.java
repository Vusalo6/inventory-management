package com.vusal.inventory_management.entity;

import com.vusal.inventory_management.OrderStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table
@Getter
@Setter
public class CustomerOrder {

    @Column(nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Long id;


    @NotNull
    @Column(nullable = false)
    private LocalDateTime createdAt;

    @NotNull
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    @OneToMany(mappedBy = "order")
    private List<OrderItem> items=new ArrayList<>();


    //Customer - customerOrder relationship
    @ManyToOne(optional = false)
    @JoinColumn(name = "customer_id",nullable = false)
    @NotNull
    private Customer customer;
}

//    CustomerOrder - Product relationship
//    @OneToMany(mappedBy = "customerOrder")
//    List<Product> products;




