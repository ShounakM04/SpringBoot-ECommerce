package com.example.shop.controller;

import com.example.shop.dto.request.OrderRequest;
import com.example.shop.model.Order;
import com.example.shop.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    @Autowired private OrderService orderService;

    @PostMapping
    public ResponseEntity<Order>createOrder(@RequestBody OrderRequest request, Principal principal){
        return ResponseEntity.ok(orderService.placeOrder(request, principal.getName()));
    }
}
