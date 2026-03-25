package com.example.shop.controller;


import com.example.shop.model.Product;
import com.example.shop.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    @Autowired private ProductService productService;

    @GetMapping
    public List<Product> getAll(){
        return productService.getAllProducts();
    }

    @GetMapping("/{id}")
    public Product getById(@PathVariable Long id){
        return productService.getProductById(id);
    }

    @GetMapping("/category/{categoryId}")
    public List<Product>getByCategory(@PathVariable Long categoryId){
        return productService.getProductsByCategory(categoryId);
    }

    @PostMapping("{categoryId}")
    @PreAuthorize("hasRole('ADMIN')")
    public Product addProduct(@RequestBody Product product, @PathVariable Long categoryId){
        return productService.saveProduct(product, categoryId);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String deleteProduct(@PathVariable Long id){
        productService.deleteProduct(id);
        return "Product deleted Successfully";
    }

}
