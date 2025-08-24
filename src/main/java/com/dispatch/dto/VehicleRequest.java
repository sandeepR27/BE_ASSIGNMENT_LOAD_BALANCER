package com.dispatch.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public class VehicleRequest {
    
    @NotBlank(message = "Vehicle ID is required")
    private String vehicleId;
    
    @NotNull(message = "Capacity is required")
    @Positive(message = "Capacity must be positive")
    private Integer capacity;
    
    @NotNull(message = "Current latitude is required")
    @DecimalMin(value = "-90.0", message = "Latitude must be between -90 and 90")
    @DecimalMax(value = "90.0", message = "Latitude must be between -90 and 90")
    private BigDecimal currentLatitude;
    
    @NotNull(message = "Current longitude is required")
    @DecimalMin(value = "-180.0", message = "Longitude must be between -180 and 180")
    @DecimalMax(value = "180.0", message = "Longitude must be between -180 and 180")
    private BigDecimal currentLongitude;
    
    @NotBlank(message = "Current address is required")
    private String currentAddress;
    
    // Default constructor
    public VehicleRequest() {}
    
    // Constructor with all fields
    public VehicleRequest(String vehicleId, Integer capacity, BigDecimal currentLatitude, 
                         BigDecimal currentLongitude, String currentAddress) {
        this.vehicleId = vehicleId;
        this.capacity = capacity;
        this.currentLatitude = currentLatitude;
        this.currentLongitude = currentLongitude;
        this.currentAddress = currentAddress;
    }
    
    // Getters and Setters
    public String getVehicleId() {
        return vehicleId;
    }
    
    public void setVehicleId(String vehicleId) {
        this.vehicleId = vehicleId;
    }
    
    public Integer getCapacity() {
        return capacity;
    }
    
    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }
    
    public BigDecimal getCurrentLatitude() {
        return currentLatitude;
    }
    
    public void setCurrentLatitude(BigDecimal currentLatitude) {
        this.currentLatitude = currentLatitude;
    }
    
    public BigDecimal getCurrentLongitude() {
        return currentLongitude;
    }
    
    public void setCurrentLongitude(BigDecimal currentLongitude) {
        this.currentLongitude = currentLongitude;
    }
    
    public String getCurrentAddress() {
        return currentAddress;
    }
    
    public void setCurrentAddress(String currentAddress) {
        this.currentAddress = currentAddress;
    }
}
