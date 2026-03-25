package com.example.ecommerce.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.CrossOrigin;


import com.example.ecommerce.entity.Product;
import com.example.ecommerce.service.ProductService;

@CrossOrigin(origins = "http://localhost:3000")   // ✅ ADD THIS
@RestController
@RequestMapping("/api")
public class ProductController {

    @Autowired
    private ProductService service;

    @GetMapping("/user/products")
    public List<Product> getProducts() {
        return service.getAllProducts();
    }

    @PostMapping("/admin/products")
    public Product addProduct(@RequestBody Product p) {
        return service.addProduct(p);
    }

    @DeleteMapping("/admin/products/{id}")
    public String deleteProduct(@PathVariable Long id) {
        service.deleteProduct(id);
        return "Deleted Successfully";
    }
}
