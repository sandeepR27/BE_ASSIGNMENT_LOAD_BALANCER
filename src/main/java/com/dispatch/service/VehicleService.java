package com.dispatch.service;

import com.dispatch.dto.VehicleRequest;
import com.dispatch.model.Vehicle;
import java.util.List;

public interface VehicleService {
    
    /**
     * Save a single vehicle
     */
    Vehicle saveVehicle(VehicleRequest vehicleRequest);
    
    /**
     * Save multiple vehicles
     */
    List<Vehicle> saveVehicles(List<VehicleRequest> vehicleRequests);
    
    /**
     * Get all vehicles
     */
    List<Vehicle> getAllVehicles();
    
    /**
     * Get vehicle by ID
     */
    Vehicle getVehicleById(String vehicleId);
    
    /**
     * Get vehicles with available capacity for a given weight
     */
    List<Vehicle> getVehiclesWithAvailableCapacity(Integer weight);
    
    /**
     * Reset all vehicle loads and distances
     */
    void resetAllVehicles();
    
    /**
     * Update vehicle load and distance
     */
    void updateVehicleLoadAndDistance(String vehicleId, Integer load, Double distance);
}
