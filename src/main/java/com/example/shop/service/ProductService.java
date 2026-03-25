package com.example.shop.service;

import com.example.shop.exception.ResourceNotFoundException;
import com.example.shop.model.Category;
import com.example.shop.model.Product;
import com.example.shop.repository.CategoryRepository;
import com.example.shop.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class ProductService {

    @Autowired private ProductRepository productRepo;
    @Autowired private CategoryRepository categoryRepo;

    public Product saveProduct(Product product, Long categoryId){
        Category category = categoryRepo.findById(categoryId).orElseThrow(()->new ResourceNotFoundException("Category Not found"));
        product.setCategory(category);
        return productRepo.save(product);
    }

    public List<Product> getAllProducts(){
        return productRepo.findAll();
    }

    public Product getProductById(Long id){
        return productRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Product not found"));
    }

    public List<Product>getProductsByCategory(Long categoryId){
        return productRepo.findByCategoryId(categoryId);
    }

    public void deleteProduct(Long id){
        if(!productRepo.existsById(id)){
            throw new ResourceNotFoundException("Cannot delete. Product not found: " + id);
        }
        productRepo.deleteById(id);
    }
}
