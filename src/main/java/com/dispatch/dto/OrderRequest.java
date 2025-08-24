package com.dispatch.dto;

import com.dispatch.model.Priority;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public class OrderRequest {
    
    @NotBlank(message = "Order ID is required")
    private String orderId;
    
    @NotNull(message = "Latitude is required")
    @DecimalMin(value = "-90.0", message = "Latitude must be between -90 and 90")
    @DecimalMax(value = "90.0", message = "Latitude must be between -90 and 90")
    private BigDecimal latitude;
    
    @NotNull(message = "Longitude is required")
    @DecimalMin(value = "-180.0", message = "Longitude must be between -180 and 180")
    @DecimalMax(value = "180.0", message = "Longitude must be between -180 and 180")
    private BigDecimal longitude;
    
    @NotBlank(message = "Address is required")
    private String address;
    
    @NotNull(message = "Package weight is required")
    @Positive(message = "Package weight must be positive")
    private Integer packageWeight;
    
    @NotNull(message = "Priority is required")
    private Priority priority;
    
    // Default constructor
    public OrderRequest() {}
    
    // Constructor with all fields
    public OrderRequest(String orderId, BigDecimal latitude, BigDecimal longitude, 
                       String address, Integer packageWeight, Priority priority) {
        this.orderId = orderId;
        this.latitude = latitude;
        this.longitude = longitude;
        this.address = address;
        this.packageWeight = packageWeight;
        this.priority = priority;
    }
    
    // Getters and Setters
    public String getOrderId() {
        return orderId;
    }
    
    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }
    
    public BigDecimal getLatitude() {
        return latitude;
    }
    
    public void setLatitude(BigDecimal latitude) {
        this.latitude = latitude;
    }
    
    public BigDecimal getLongitude() {
        return longitude;
    }
    
    public void setLongitude(BigDecimal longitude) {
        this.longitude = longitude;
    }
    
    public String getAddress() {
        return address;
    }
    
    public void setAddress(String address) {
        this.address = address;
    }
    
    public Integer getPackageWeight() {
        return packageWeight;
    }
    
    public void setPackageWeight(Integer packageWeight) {
        this.packageWeight = packageWeight;
    }
    
    public Priority getPriority() {
        return priority;
    }
    
    public void setPriority(Priority priority) {
        this.priority = priority;
    }
}
