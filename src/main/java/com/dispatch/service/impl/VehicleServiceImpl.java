package com.dispatch.service.impl;

import com.dispatch.dto.VehicleRequest;
import com.dispatch.model.Vehicle;
import com.dispatch.repository.VehicleRepository;
import com.dispatch.service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class VehicleServiceImpl implements VehicleService {
    
    @Autowired
    private VehicleRepository vehicleRepository;
    
    @Override
    public Vehicle saveVehicle(VehicleRequest vehicleRequest) {
        Vehicle vehicle = new Vehicle(
            vehicleRequest.getVehicleId(),
            vehicleRequest.getCapacity(),
            vehicleRequest.getCurrentLatitude(),
            vehicleRequest.getCurrentLongitude(),
            vehicleRequest.getCurrentAddress()
        );
        return vehicleRepository.save(vehicle);
    }
    
    @Override
    public List<Vehicle> saveVehicles(List<VehicleRequest> vehicleRequests) {
        List<Vehicle> vehicles = vehicleRequests.stream()
            .map(this::saveVehicle)
            .collect(Collectors.toList());
        return vehicleRepository.saveAll(vehicles);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Vehicle> getAllVehicles() {
        return vehicleRepository.findAll();
    }
    
    @Override
    @Transactional(readOnly = true)
    public Vehicle getVehicleById(String vehicleId) {
        return vehicleRepository.findById(vehicleId)
            .orElseThrow(() -> new IllegalArgumentException("Vehicle not found with ID: " + vehicleId));
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Vehicle> getVehiclesWithAvailableCapacity(Integer weight) {
        return vehicleRepository.findVehiclesWithAvailableCapacity(weight);
    }
    
    @Override
    public void resetAllVehicles() {
        vehicleRepository.resetAllVehicles();
    }
    
    @Override
    public void updateVehicleLoadAndDistance(String vehicleId, Integer load, Double distance) {
        vehicleRepository.updateVehicleLoadAndDistance(vehicleId, load, distance);
    }
}
