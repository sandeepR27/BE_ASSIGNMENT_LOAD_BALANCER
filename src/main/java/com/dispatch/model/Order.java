package com.dispatch.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Entity
@Table(name = "orders")
public class Order {
    
    @Id
    @Column(name = "order_id")
    private String orderId;
    
    @NotNull(message = "Latitude is required")
    @DecimalMin(value = "-90.0", message = "Latitude must be between -90 and 90")
    @DecimalMax(value = "90.0", message = "Latitude must be between -90 and 90")
    @Column(name = "latitude", precision = 10, scale = 6)
    private BigDecimal latitude;
    
    @NotNull(message = "Longitude is required")
    @DecimalMin(value = "-180.0", message = "Longitude must be between -180 and 180")
    @DecimalMax(value = "180.0", message = "Longitude must be between -180 and 180")
    @Column(name = "longitude", precision = 10, scale = 6)
    private BigDecimal longitude;
    
    @NotBlank(message = "Address is required")
    @Column(name = "address", length = 500)
    private String address;
    
    @NotNull(message = "Package weight is required")
    @Positive(message = "Package weight must be positive")
    @Column(name = "package_weight")
    private Integer packageWeight;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "priority")
    private Priority priority;
    
    @Column(name = "assigned_vehicle_id")
    private String assignedVehicleId;
    
    @Column(name = "is_assigned")
    private Boolean isAssigned = false;
    
    // Default constructor
    public Order() {}
    
    // Constructor with all fields
    public Order(String orderId, BigDecimal latitude, BigDecimal longitude, 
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
    
    public String getAssignedVehicleId() {
        return assignedVehicleId;
    }
    
    public void setAssignedVehicleId(String assignedVehicleId) {
        this.assignedVehicleId = assignedVehicleId;
    }
    
    public Boolean getIsAssigned() {
        return isAssigned;
    }
    
    public void setIsAssigned(Boolean isAssigned) {
        this.isAssigned = isAssigned;
    }
    
    @Override
    public String toString() {
        return "Order{" +
                "orderId='" + orderId + '\'' +
                ", latitude=" + latitude +
                ", longitude=" + longitude +
                ", address='" + address + '\'' +
                ", packageWeight=" + packageWeight +
                ", priority=" + priority +
                ", assignedVehicleId='" + assignedVehicleId + '\'' +
                ", isAssigned=" + isAssigned +
                '}';
    }
}
