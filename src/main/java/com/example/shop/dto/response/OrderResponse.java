package com.example.shop.dto.response;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class OrderResponse {
    private Long orderId;
    private Double totalAmount;
    private LocalDateTime orderDate;
    private List<OrderItemDetail> items;
}

@Data
class OrderItemDetail {
    private String productName;
    private Integer quantity;
    private Double priceAtPurchase;
}