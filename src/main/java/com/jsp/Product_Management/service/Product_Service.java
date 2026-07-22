package com.jsp.Product_Management.service;

import com.jsp.Product_Management.dao.Product_Repo;
import com.jsp.Product_Management.entity.Product;
import com.jsp.Product_Management.exception.ProductNotFoundException;
import com.jsp.Product_Management.exception.UserNotFound;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
public class Product_Service {
    private final Product_Repo productRepo;

@Autowired
    public Product_Service(Product_Repo productRepo) {
        this.productRepo = productRepo;
    }

    public Product saveProduct(Product product) {
    return productRepo.save(product);
    }


    public Product findById1(int id) {
        return

                productRepo.findById(id).orElseThrow(()->new ProductNotFoundException("product "+id +"not exist"));
    }
//Find by name
    public List<Product> findByName(String name) {
    return productRepo.findByName(name);
    }

    public List<Product> findAll() {
    return productRepo.findAll();
    }

    public List<Product> findByPrice(double productPrice) {
    return productRepo.findAll();
    }

    public List<Product> findByproductNameAndProductPrice(String productName , double productPrize) {
        return productRepo.findByproductNameAndProductPrice(productName , productPrize);
    }

    public Product updateProductName(int productId, String productName) {

    Product prod=findById1(productId);
    prod.setProductName(productName);

    return productRepo.save(prod);
    }

    public Product updatePass(int productId, String pass) {
        Product prod = findById1(productId);
        prod.setPass(pass);
        return productRepo.save(prod);
    }

    public List<Product> findBypass(String pass) {
    return productRepo.findBypass(pass);
    }



    public List<Product> findByProductIdAndPass(int productId, String pass) {
    Product product = findById1(productId);

    if(product.getPass().equals(pass)  &&  product.getProductId()==productId) {
        return productRepo.findByProductIdAndPass(productId, pass);
//    } else if (product==null) {
//        throw new UserNotFound("Id will be incorrect");
//    }
    }

        throw new UserNotFound("Passoword and product id will be  is unidentify");



    }
}
