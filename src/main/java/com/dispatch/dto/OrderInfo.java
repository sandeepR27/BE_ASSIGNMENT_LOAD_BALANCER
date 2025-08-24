package com.dispatch.dto;

import com.dispatch.model.Priority;
import java.math.BigDecimal;

public class OrderInfo {
    
    private String orderId;
    private BigDecimal latitude;
    private BigDecimal longitude;
    private String address;
    private Integer packageWeight;
    private Priority priority;
    
    // Default constructor
    public OrderInfo() {}
    
    // Constructor with all fields
    public OrderInfo(String orderId, BigDecimal latitude, BigDecimal longitude, 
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
