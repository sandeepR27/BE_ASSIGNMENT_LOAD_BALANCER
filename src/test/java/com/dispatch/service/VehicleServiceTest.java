package com.dispatch.service;

import com.dispatch.dto.VehicleRequest;
import com.dispatch.model.Vehicle;
import com.dispatch.repository.VehicleRepository;
import com.dispatch.service.impl.VehicleServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class VehicleServiceTest {
    
    @Mock
    private VehicleRepository vehicleRepository;
    
    @InjectMocks
    private VehicleServiceImpl vehicleService;
    
    private VehicleRequest vehicleRequest;
    private Vehicle vehicle;
    
    @BeforeEach
    void setUp() {
        vehicleRequest = new VehicleRequest(
            "VEH001",
            100,
            new BigDecimal("12.9716"),
            new BigDecimal("77.6413"),
            "Indiranagar, Bangalore, Karnataka, India"
        );
        
        vehicle = new Vehicle(
            "VEH001",
            100,
            new BigDecimal("12.9716"),
            new BigDecimal("77.6413"),
            "Indiranagar, Bangalore, Karnataka, India"
        );
    }
    
    @Test
    void testSaveVehicle() {
        when(vehicleRepository.save(any(Vehicle.class))).thenReturn(vehicle);
        
        Vehicle result = vehicleService.saveVehicle(vehicleRequest);
        
        assertNotNull(result);
        assertEquals("VEH001", result.getVehicleId());
        assertEquals(100, result.getCapacity());
        assertEquals(0, result.getCurrentLoad());
        verify(vehicleRepository).save(any(Vehicle.class));
    }
    
    @Test
    void testSaveVehicles() {
        List<VehicleRequest> requests = Arrays.asList(vehicleRequest);
        List<Vehicle> vehicles = Arrays.asList(vehicle);
        
        when(vehicleRepository.saveAll(any())).thenReturn(vehicles);
        
        List<Vehicle> result = vehicleService.saveVehicles(requests);
        
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("VEH001", result.get(0).getVehicleId());
        verify(vehicleRepository).saveAll(any());
    }
    
    @Test
    void testGetAllVehicles() {
        List<Vehicle> vehicles = Arrays.asList(vehicle);
        when(vehicleRepository.findAll()).thenReturn(vehicles);
        
        List<Vehicle> result = vehicleService.getAllVehicles();
        
        assertNotNull(result);
        assertEquals(1, result.size());
        verify(vehicleRepository).findAll();
    }
    
    @Test
    void testGetVehicleById() {
        when(vehicleRepository.findById("VEH001")).thenReturn(Optional.of(vehicle));
        
        Vehicle result = vehicleService.getVehicleById("VEH001");
        
        assertNotNull(result);
        assertEquals("VEH001", result.getVehicleId());
        verify(vehicleRepository).findById("VEH001");
    }
    
    @Test
    void testGetVehicleByIdNotFound() {
        when(vehicleRepository.findById("INVALID")).thenReturn(Optional.empty());
        
        assertThrows(IllegalArgumentException.class, () -> {
            vehicleService.getVehicleById("INVALID");
        });
    }
    
    @Test
    void testGetVehiclesWithAvailableCapacity() {
        List<Vehicle> vehicles = Arrays.asList(vehicle);
        when(vehicleRepository.findVehiclesWithAvailableCapacity(50)).thenReturn(vehicles);
        
        List<Vehicle> result = vehicleService.getVehiclesWithAvailableCapacity(50);
        
        assertNotNull(result);
        assertEquals(1, result.size());
        verify(vehicleRepository).findVehiclesWithAvailableCapacity(50);
    }
    
    @Test
    void testResetAllVehicles() {
        doNothing().when(vehicleRepository).resetAllVehicles();
        
        vehicleService.resetAllVehicles();
        
        verify(vehicleRepository).resetAllVehicles();
    }
    
    @Test
    void testUpdateVehicleLoadAndDistance() {
        doNothing().when(vehicleRepository).updateVehicleLoadAndDistance("VEH001", 50, 25.5);
        
        vehicleService.updateVehicleLoadAndDistance("VEH001", 50, 25.5);
        
        verify(vehicleRepository).updateVehicleLoadAndDistance("VEH001", 50, 25.5);
    }
    
    @Test
    void testVehicleRemainingCapacity() {
        vehicle.setCurrentLoad(30);
        assertEquals(70, vehicle.getRemainingCapacity());
    }
}
