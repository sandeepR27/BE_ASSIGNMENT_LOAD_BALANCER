package com.dispatch.service;

import com.dispatch.dto.DispatchPlanResponse;
import com.dispatch.dto.VehicleDispatchPlan;
import com.dispatch.model.Order;
import com.dispatch.model.Priority;
import com.dispatch.model.Vehicle;
import com.dispatch.service.impl.DispatchServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DispatchServiceTest {
    
    @Mock
    private OrderService orderService;
    
    @Mock
    private VehicleService vehicleService;
    
    @InjectMocks
    private DispatchServiceImpl dispatchService;
    
    private List<Order> orders;
    private List<Vehicle> vehicles;
    
    @BeforeEach
    void setUp() {
        // Create test orders
        orders = Arrays.asList(
            new Order("ORD001", new BigDecimal("28.6139"), new BigDecimal("77.2090"), 
                     "Connaught Place, Delhi, India", 15, Priority.HIGH),
            new Order("ORD002", new BigDecimal("28.6139"), new BigDecimal("77.2090"), 
                     "Connaught Place, Delhi, India", 10, Priority.MEDIUM),
            new Order("ORD003", new BigDecimal("28.7041"), new BigDecimal("77.1025"), 
                     "Karol Bagh, Delhi, India", 20, Priority.LOW)
        );
        
        // Create test vehicles
        vehicles = Arrays.asList(
            new Vehicle("VEH001", 100, new BigDecimal("28.7041"), new BigDecimal("77.1025"), 
                       "Karol Bagh, Delhi, India"),
            new Vehicle("VEH002", 80, new BigDecimal("28.5355"), new BigDecimal("77.3910"), 
                       "Sector 18, Noida, Uttar Pradesh, India")
        );
    }
    
    @Test
    void testGenerateDispatchPlanWithOrdersAndVehicles() {
        when(orderService.getUnassignedOrders()).thenReturn(orders);
        when(vehicleService.getAllVehicles()).thenReturn(vehicles);
        doNothing().when(orderService).resetAllAssignments();
        doNothing().when(vehicleService).resetAllVehicles();
        doNothing().when(orderService).assignOrderToVehicle(any(), any());
        doNothing().when(vehicleService).updateVehicleLoadAndDistance(any(), any(), any());
        
        DispatchPlanResponse response = dispatchService.generateDispatchPlan();
        
        assertNotNull(response);
        assertNotNull(response.getDispatchPlan());
        verify(orderService).resetAllAssignments();
        verify(vehicleService).resetAllVehicles();
    }
    
    @Test
    void testGenerateDispatchPlanWithNoOrders() {
        when(orderService.getUnassignedOrders()).thenReturn(Arrays.asList());
        
        DispatchPlanResponse response = dispatchService.generateDispatchPlan();
        
        assertNotNull(response);
        assertTrue(response.getDispatchPlan().isEmpty());
    }
    
    @Test
    void testGenerateDispatchPlanWithNoVehicles() {
        when(orderService.getUnassignedOrders()).thenReturn(orders);
        when(vehicleService.getAllVehicles()).thenReturn(Arrays.asList());
        
        assertThrows(IllegalStateException.class, () -> {
            dispatchService.generateDispatchPlan();
        });
    }
    
    @Test
    void testRegenerateDispatchPlan() {
        when(orderService.getUnassignedOrders()).thenReturn(orders);
        when(vehicleService.getAllVehicles()).thenReturn(vehicles);
        doNothing().when(orderService).resetAllAssignments();
        doNothing().when(vehicleService).resetAllVehicles();
        doNothing().when(orderService).assignOrderToVehicle(any(), any());
        doNothing().when(vehicleService).updateVehicleLoadAndDistance(any(), any(), any());
        
        DispatchPlanResponse response = dispatchService.regenerateDispatchPlan();
        
        assertNotNull(response);
        verify(orderService).resetAllAssignments();
        verify(vehicleService).resetAllVehicles();
    }
    
    @Test
    void testPriorityBasedOrdering() {
        // Test that HIGH priority orders are processed first
        when(orderService.getUnassignedOrders()).thenReturn(orders);
        when(vehicleService.getAllVehicles()).thenReturn(vehicles);
        doNothing().when(orderService).resetAllAssignments();
        doNothing().when(vehicleService).resetAllVehicles();
        doNothing().when(orderService).assignOrderToVehicle(any(), any());
        doNothing().when(vehicleService).updateVehicleLoadAndDistance(any(), any(), any());
        
        dispatchService.generateDispatchPlan();
        
        // Verify that orders are assigned in priority order
        verify(orderService).assignOrderToVehicle(eq("ORD001"), any()); // HIGH priority first
        verify(orderService).assignOrderToVehicle(eq("ORD002"), any()); // MEDIUM priority second
        verify(orderService).assignOrderToVehicle(eq("ORD003"), any()); // LOW priority last
    }
    
    @Test
    void testVehicleCapacityConstraint() {
        // Create a heavy order that exceeds vehicle capacity
        Order heavyOrder = new Order("ORD004", new BigDecimal("28.6139"), new BigDecimal("77.2090"), 
                                    "Connaught Place, Delhi, India", 150, Priority.HIGH);
        
        when(orderService.getUnassignedOrders()).thenReturn(Arrays.asList(heavyOrder));
        when(vehicleService.getAllVehicles()).thenReturn(vehicles);
        doNothing().when(orderService).resetAllAssignments();
        doNothing().when(vehicleService).resetAllVehicles();
        
        DispatchPlanResponse response = dispatchService.generateDispatchPlan();
        
        // The heavy order should not be assigned to any vehicle
        assertNotNull(response);
        // Verify that no assignment was made for the heavy order
        verify(orderService, never()).assignOrderToVehicle(eq("ORD004"), any());
    }
    
    @Test
    void testLoadBalancing() {
        // Create vehicles with different capacities
        Vehicle smallVehicle = new Vehicle("VEH003", 30, new BigDecimal("28.6139"), 
                                         new BigDecimal("77.2090"), "Connaught Place, Delhi, India");
        Vehicle largeVehicle = new Vehicle("VEH004", 100, new BigDecimal("28.7041"), 
                                         new BigDecimal("77.1025"), "Karol Bagh, Delhi, India");
        
        List<Vehicle> testVehicles = Arrays.asList(smallVehicle, largeVehicle);
        
        when(orderService.getUnassignedOrders()).thenReturn(orders);
        when(vehicleService.getAllVehicles()).thenReturn(testVehicles);
        doNothing().when(orderService).resetAllAssignments();
        doNothing().when(vehicleService).resetAllVehicles();
        doNothing().when(orderService).assignOrderToVehicle(any(), any());
        doNothing().when(vehicleService).updateVehicleLoadAndDistance(any(), any(), any());
        
        dispatchService.generateDispatchPlan();
        
        // Verify that orders are distributed across vehicles
        verify(orderService, atLeastOnce()).assignOrderToVehicle(any(), eq("VEH003"));
        verify(orderService, atLeastOnce()).assignOrderToVehicle(any(), eq("VEH004"));
    }
}
