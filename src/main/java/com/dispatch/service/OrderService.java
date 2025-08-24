package com.dispatch.service;

import com.dispatch.dto.OrderRequest;
import com.dispatch.model.Order;
import java.util.List;

public interface OrderService {
    
    /**
     * Save a single order
     */
    Order saveOrder(OrderRequest orderRequest);
    
    /**
     * Save multiple orders
     */
    List<Order> saveOrders(List<OrderRequest> orderRequests);
    
    /**
     * Get all orders
     */
    List<Order> getAllOrders();
    
    /**
     * Get all unassigned orders
     */
    List<Order> getUnassignedOrders();
    
    /**
     * Get orders by priority
     */
    List<Order> getOrdersByPriority(String priority);
    
    /**
     * Get orders assigned to a specific vehicle
     */
    List<Order> getOrdersByVehicle(String vehicleId);
    
    /**
     * Reset all order assignments
     */
    void resetAllAssignments();
    
    /**
     * Assign an order to a vehicle
     */
    void assignOrderToVehicle(String orderId, String vehicleId);
}
