package com.example.shop.dto.request;

import lombok.Data;
import java.util.List;

public class OrderRequest {
    private List<OrderItemRequest> items;

    public List<OrderItemRequest> getItems(){
        return items;
    }
}

