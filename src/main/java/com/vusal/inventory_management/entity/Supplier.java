package com.vusal.inventory_management.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;


@AllArgsConstructor
@NoArgsConstructor
@Table
@Getter
@Setter
@Entity
public class Supplier {


    @NotBlank
    @Column(length = 30,nullable = false)
    private String name;


    @Column
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Long id;


    @NotBlank
    @Column(length = 20,nullable = false,unique = true)
    @Email
    private String email;


    @NotBlank
    @Column(length = 15,nullable = false)
    private String number;


    @NotBlank
    @Column(length = 35,nullable = false)
    private String address;

    @OneToMany(mappedBy = "supplier")
    private List<Product> products=new ArrayList<>();

}
