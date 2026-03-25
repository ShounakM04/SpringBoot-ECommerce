package com.example.shop.service;

import com.example.shop.dto.request.OrderItemRequest;
import com.example.shop.dto.request.OrderRequest;
import com.example.shop.exception.ResourceNotFoundException;
import com.example.shop.model.Order;
import com.example.shop.model.OrderItem;
import com.example.shop.model.Product;
import com.example.shop.model.User;
import com.example.shop.repository.OrderRepository;
import com.example.shop.repository.ProductRepository;
import com.example.shop.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Optional;
@Service
public class OrderService {
    @Autowired private OrderRepository orderRepo;
    @Autowired private ProductRepository productRepo;
    @Autowired private UserRepository userRepo;

    @Transactional
    public Order placeOrder(OrderRequest request, String userEmail){
        User user = userRepo.findByEmail(userEmail)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        Order order = new Order();
        order.setUser(user);
        order.setItems(new ArrayList<>());
        double total = 0;
        for(OrderItemRequest itemDto: request.getItems()){
            Product product = productRepo.findById(itemDto.getProductId()).orElseThrow(() -> new ResourceNotFoundException("Product not found"));;
            if(product.getStock() < itemDto.getQuantity()){
                throw new RuntimeException("Insufficient stock for " + product.getName());
            }
            product.setStock(product.getStock() - itemDto.getQuantity());
            OrderItem item = new OrderItem();
            item.setOrder(order);
            item.setProduct(product);
            item.setQuantity(itemDto.getQuantity());
            item.setPriceAtPurchase(product.getPrice());

            total += (product.getPrice() * itemDto.getQuantity());
            order.getItems().add(item);
        }
        order.setTotalAmount(total);
        return orderRepo.save(order);
    }
}
