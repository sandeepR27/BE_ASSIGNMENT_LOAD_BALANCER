package com.dispatch.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import java.util.List;

public class OrdersRequest {
    
    @NotEmpty(message = "Orders list cannot be empty")
    @Size(max = 1000, message = "Maximum 1000 orders allowed per request")
    @Valid
    private List<OrderRequest> orders;
    
    // Default constructor
    public OrdersRequest() {}
    
    // Constructor with all fields
    public OrdersRequest(List<OrderRequest> orders) {
        this.orders = orders;
    }
    
    // Getters and Setters
    public List<OrderRequest> getOrders() {
        return orders;
    }
    
    public void setOrders(List<OrderRequest> orders) {
        this.orders = orders;
    }
}
