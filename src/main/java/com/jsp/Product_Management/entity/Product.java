package com.jsp.Product_Management.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "Product1")
public class Product {
    @Id
    private int productId;
    private String pass;
    private String productName;
    private double productPrice;



}
