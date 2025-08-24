package com.dispatch.repository;

import com.dispatch.model.Order;
import com.dispatch.model.Priority;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, String> {
    
    /**
     * Find all unassigned orders
     */
    List<Order> findByIsAssignedFalse();
    
    /**
     * Find all unassigned orders by priority
     */
    List<Order> findByIsAssignedFalseAndPriorityOrderByOrderId(Priority priority);
    
    /**
     * Find all orders assigned to a specific vehicle
     */
    List<Order> findByAssignedVehicleId(String vehicleId);
    
    /**
     * Find all orders by priority
     */
    List<Order> findByPriorityOrderByOrderId(Priority priority);
    
    /**
     * Count unassigned orders by priority
     */
    long countByIsAssignedFalseAndPriority(Priority priority);
    
    /**
     * Update order assignment
     */
    @Modifying
    @Query("UPDATE Order o SET o.assignedVehicleId = :vehicleId, o.isAssigned = true WHERE o.orderId = :orderId")
    void assignOrderToVehicle(@Param("orderId") String orderId, @Param("vehicleId") String vehicleId);
    
    /**
     * Reset all order assignments
     */
    @Modifying
    @Query("UPDATE Order o SET o.assignedVehicleId = null, o.isAssigned = false")
    void resetAllAssignments();
}
