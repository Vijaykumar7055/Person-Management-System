package com.jsp.Product_Management.controller;

import com.jsp.Product_Management.entity.Product;
import com.jsp.Product_Management.service.Product_Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Product")
public class Product_Controller {
    @Autowired
Product_Service productService;

    @PostMapping
    public Product save(@RequestBody Product product){
    return productService.saveProduct(product);
    }

    @GetMapping("/byid")
    public Product findById(@RequestParam int product_Id ){
        return productService.findById1(product_Id);
    }

    @GetMapping("/byproductName")
    public Product findBYproductName(@RequestParam int productName ){
        return productService.findById1(productName);
    }

    @GetMapping("/findAll")
    public List<Product> findAll( ){
        return productService.findAll();
    }

//    find by name
    @GetMapping("/byname")
    public List<Product> findByName(@RequestParam String product_Name){
        return productService.findByName(product_Name);

    }

//    find by price
    @GetMapping("/byprice")
    public  List<Product> findByPrice(@RequestParam double product_price){
        return productService.findByPrice(product_price);
    }

@GetMapping("/findByProductName")
    public List<Product> findByproductNameAndProductPrice(@RequestParam String productName ,@RequestParam double productPrice) {
        return productService.findByproductNameAndProductPrice(productName , productPrice );
    }

    @PutMapping("/update")
 public Product updateProductName(int productId,String productName){
       return productService.updateProductName(productId,productName);
 }

@PatchMapping("/updatePass/{productId}")
    public Product updatePass(@PathVariable int productId,@RequestParam String pass){
        return productService.updatePass(productId, pass);
}
@GetMapping("/byPass/{pass}")
    public List<Product> findBypass(@PathVariable String pass){
        return productService.findBypass(pass);
}

@GetMapping("/login")
    public List<Product> findByProductIdAndPass(@RequestParam int productId ,@RequestParam String pass){
        return productService.findByProductIdAndPass(productId , pass);
    }

}
