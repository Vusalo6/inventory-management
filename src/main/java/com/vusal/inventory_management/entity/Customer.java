package com.vusal.inventory_management.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.ArrayList;
import java.util.List;


@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table
@Getter
@Setter
public class Customer {

    @Column
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Long id;

    @NotBlank @Column(length = 20,nullable = false)

    private String name;

    @NotBlank @Column(length = 30,nullable = false)
    private String surname;

    @NotBlank @Column(length = 30,unique = true,nullable = false)
    private String email;

    @NotBlank @Column(length = 15, unique = true,nullable = false)
    private String number;

    //Customer - customerOrder relationship
    @OneToMany(mappedBy = "customer")
    private List<CustomerOrder> customerOrders=new ArrayList<>();

}
