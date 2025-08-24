package com.dispatch.service.impl;

import com.dispatch.dto.DispatchPlanResponse;
import com.dispatch.dto.OrderInfo;
import com.dispatch.dto.VehicleDispatchPlan;
import com.dispatch.model.Order;
import com.dispatch.model.Priority;
import com.dispatch.model.Vehicle;
import com.dispatch.service.DispatchService;
import com.dispatch.service.OrderService;
import com.dispatch.service.VehicleService;
import com.dispatch.util.DistanceCalculator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

@Service
@Transactional
public class DispatchServiceImpl implements DispatchService {
    
    @Autowired
    private OrderService orderService;
    
    @Autowired
    private VehicleService vehicleService;
    
    @Override
    public DispatchPlanResponse generateDispatchPlan() {
        // Get all unassigned orders and vehicles
        List<Order> unassignedOrders = orderService.getUnassignedOrders();
        List<Vehicle> vehicles = vehicleService.getAllVehicles();
        
        if (unassignedOrders.isEmpty()) {
            return new DispatchPlanResponse(new ArrayList<>());
        }
        
        if (vehicles.isEmpty()) {
            throw new IllegalStateException("No vehicles available for dispatch");
        }
        
        // Reset all assignments first
        resetAllAssignments();
        
        // Sort orders by priority (HIGH -> MEDIUM -> LOW) and then by weight (ascending)
        List<Order> sortedOrders = unassignedOrders.stream()
            .sorted(Comparator
                .comparing(Order::getPriority, (p1, p2) -> {
                    if (p1 == Priority.HIGH && p2 != Priority.HIGH) return -1;
                    if (p1 == Priority.MEDIUM && p2 == Priority.LOW) return -1;
                    if (p1 == Priority.LOW && p2 != Priority.LOW) return 1;
                    return 0;
                })
                .thenComparing(Order::getPackageWeight))
            .collect(Collectors.toList());
        
        // Sort vehicles by current load (ascending) to balance the load
        List<Vehicle> sortedVehicles = vehicles.stream()
            .sorted(Comparator.comparing(Vehicle::getCurrentLoad))
            .collect(Collectors.toList());
        
        // Assign orders to vehicles
        Map<String, List<Order>> vehicleAssignments = new HashMap<>();
        Map<String, Double> vehicleDistances = new HashMap<>();
        
        for (Order order : sortedOrders) {
            Vehicle bestVehicle = findBestVehicleForOrder(order, sortedVehicles, vehicleAssignments);
            
            if (bestVehicle != null) {
                // Assign order to vehicle
                orderService.assignOrderToVehicle(order.getOrderId(), bestVehicle.getVehicleId());
                
                // Update vehicle assignments
                vehicleAssignments.computeIfAbsent(bestVehicle.getVehicleId(), k -> new ArrayList<>()).add(order);
                
                // Calculate and update distance
                double distance = calculateTotalDistanceForVehicle(bestVehicle, vehicleAssignments.get(bestVehicle.getVehicleId()));
                vehicleDistances.put(bestVehicle.getVehicleId(), distance);
                
                // Update vehicle load
                int newLoad = bestVehicle.getCurrentLoad() + order.getPackageWeight();
                vehicleService.updateVehicleLoadAndDistance(bestVehicle.getVehicleId(), newLoad, distance);
                bestVehicle.setCurrentLoad(newLoad);
            }
        }
        
        // Build response
        List<VehicleDispatchPlan> dispatchPlans = new ArrayList<>();
        for (Vehicle vehicle : vehicles) {
            List<Order> assignedOrders = vehicleAssignments.getOrDefault(vehicle.getVehicleId(), new ArrayList<>());
            if (!assignedOrders.isEmpty()) {
                List<OrderInfo> orderInfos = assignedOrders.stream()
                    .map(this::convertToOrderInfo)
                    .collect(Collectors.toList());
                
                double totalDistance = vehicleDistances.getOrDefault(vehicle.getVehicleId(), 0.0);
                
                VehicleDispatchPlan plan = new VehicleDispatchPlan(
                    vehicle.getVehicleId(),
                    vehicle.getCurrentLoad(),
                    DistanceCalculator.formatDistance(totalDistance),
                    orderInfos
                );
                dispatchPlans.add(plan);
            }
        }
        
        return new DispatchPlanResponse(dispatchPlans);
    }
    
    @Override
    public DispatchPlanResponse regenerateDispatchPlan() {
        // Don't call resetAllAssignments here since generateDispatchPlan() already does it
        return generateDispatchPlan();
    }
    
    private Vehicle findBestVehicleForOrder(Order order, List<Vehicle> vehicles, 
                                          Map<String, List<Order>> vehicleAssignments) {
        Vehicle bestVehicle = null;
        double bestScore = Double.MAX_VALUE;
        
        for (Vehicle vehicle : vehicles) {
            // Check if vehicle has capacity
            if (vehicle.getRemainingCapacity() < order.getPackageWeight()) {
                continue;
            }
            
            // Calculate score based on distance and current load
            double distance = calculateDistanceToOrder(vehicle, order);
            double loadFactor = vehicle.getCurrentLoad() / (double) vehicle.getCapacity();
            double score = distance + (loadFactor * 10); // Weight load factor
            
            if (score < bestScore) {
                bestScore = score;
                bestVehicle = vehicle;
            }
        }
        
        return bestVehicle;
    }
    
    private double calculateDistanceToOrder(Vehicle vehicle, Order order) {
        return DistanceCalculator.calculateDistance(
            vehicle.getCurrentLatitude(),
            vehicle.getCurrentLongitude(),
            order.getLatitude(),
            order.getLongitude()
        );
    }
    
    private double calculateTotalDistanceForVehicle(Vehicle vehicle, List<Order> orders) {
        if (orders.isEmpty()) {
            return 0.0;
        }
        
        double totalDistance = 0.0;
        BigDecimal currentLat = vehicle.getCurrentLatitude();
        BigDecimal currentLon = vehicle.getCurrentLongitude();
        
        for (Order order : orders) {
            double distance = DistanceCalculator.calculateDistance(
                currentLat, currentLon, order.getLatitude(), order.getLongitude()
            );
            totalDistance += distance;
            
            // Update current position to this order's location
            currentLat = order.getLatitude();
            currentLon = order.getLongitude();
        }
        
        return totalDistance;
    }
    
    private OrderInfo convertToOrderInfo(Order order) {
        return new OrderInfo(
            order.getOrderId(),
            order.getLatitude(),
            order.getLongitude(),
            order.getAddress(),
            order.getPackageWeight(),
            order.getPriority()
        );
    }
    
    private void resetAllAssignments() {
        orderService.resetAllAssignments();
        vehicleService.resetAllVehicles();
    }
}
