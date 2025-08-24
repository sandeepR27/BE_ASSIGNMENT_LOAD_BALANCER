package com.dispatch.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Entity
@Table(name = "vehicles")
public class Vehicle {
    
    @Id
    @Column(name = "vehicle_id")
    private String vehicleId;
    
    @NotNull(message = "Capacity is required")
    @Positive(message = "Capacity must be positive")
    @Column(name = "capacity")
    private Integer capacity;
    
    @NotNull(message = "Current latitude is required")
    @DecimalMin(value = "-90.0", message = "Latitude must be between -90 and 90")
    @DecimalMax(value = "90.0", message = "Latitude must be between -90 and 90")
    @Column(name = "current_latitude", precision = 10, scale = 6)
    private BigDecimal currentLatitude;
    
    @NotNull(message = "Current longitude is required")
    @DecimalMin(value = "-180.0", message = "Longitude must be between -180 and 180")
    @DecimalMax(value = "180.0", message = "Longitude must be between -180 and 180")
    @Column(name = "current_longitude", precision = 10, scale = 6)
    private BigDecimal currentLongitude;
    
    @NotBlank(message = "Current address is required")
    @Column(name = "current_address", length = 500)
    private String currentAddress;
    
    @Column(name = "current_load")
    private Integer currentLoad = 0;
    
    @Column(name = "total_distance")
    private Double totalDistance = 0.0;
    
    // Default constructor
    public Vehicle() {}
    
    // Constructor with all fields
    public Vehicle(String vehicleId, Integer capacity, BigDecimal currentLatitude, 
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
    
    public Integer getCurrentLoad() {
        return currentLoad;
    }
    
    public void setCurrentLoad(Integer currentLoad) {
        this.currentLoad = currentLoad;
    }
    
    public Double getTotalDistance() {
        return totalDistance;
    }
    
    public void setTotalDistance(Double totalDistance) {
        this.totalDistance = totalDistance;
    }
    
    public Integer getRemainingCapacity() {
        return capacity - currentLoad;
    }
    
    @Override
    public String toString() {
        return "Vehicle{" +
                "vehicleId='" + vehicleId + '\'' +
                ", capacity=" + capacity +
                ", currentLatitude=" + currentLatitude +
                ", currentLongitude=" + currentLongitude +
                ", currentAddress='" + currentAddress + '\'' +
                ", currentLoad=" + currentLoad +
                ", totalDistance=" + totalDistance +
                '}';
    }
}
