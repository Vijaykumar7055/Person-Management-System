package com.jsp.Product_Management.dao;

import com.jsp.Product_Management.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface Product_Repo extends JpaRepository<Product , Integer> {
    @Query("SELECT p FROM Product p WHERE p.productName = ?1")
    List<Product> findByName(String name);


    List<Product> findByproductNameAndProductPrice(String productName, double productPrize);

    
    List<Product> findBypass(String pass);

    List<Product> findByProductIdAndPass(int productId, String pass);
}
