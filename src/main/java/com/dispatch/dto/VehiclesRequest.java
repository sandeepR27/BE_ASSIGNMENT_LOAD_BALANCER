package com.dispatch.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import java.util.List;

public class VehiclesRequest {
    
    @NotEmpty(message = "Vehicles list cannot be empty")
    @Size(max = 100, message = "Maximum 100 vehicles allowed per request")
    @Valid
    private List<VehicleRequest> vehicles;
    
    // Default constructor
    public VehiclesRequest() {}
    
    // Constructor with all fields
    public VehiclesRequest(List<VehicleRequest> vehicles) {
        this.vehicles = vehicles;
    }
    
    // Getters and Setters
    public List<VehicleRequest> getVehicles() {
        return vehicles;
    }
    
    public void setVehicles(List<VehicleRequest> vehicles) {
        this.vehicles = vehicles;
    }
}
