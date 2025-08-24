package com.dispatch.controller;

import com.dispatch.dto.*;
import com.dispatch.service.DispatchService;
import com.dispatch.service.OrderService;
import com.dispatch.service.VehicleService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dispatch")
@CrossOrigin(origins = "*")
public class DispatchController {
    
    @Autowired
    private OrderService orderService;
    
    @Autowired
    private VehicleService vehicleService;
    
    @Autowired
    private DispatchService dispatchService;
    
    /**
     * POST /api/dispatch/orders
     * Accept delivery orders
     */
    @PostMapping("/orders")
    public ResponseEntity<ApiResponse> acceptOrders(@Valid @RequestBody OrdersRequest request) {
        try {
            orderService.saveOrders(request.getOrders());
            return ResponseEntity.ok(new ApiResponse("Delivery orders accepted.", "success"));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new ApiResponse("Error accepting orders: " + e.getMessage(), "error"));
        }
    }
    
    /**
     * POST /api/dispatch/vehicles
     * Accept fleet details
     */
    @PostMapping("/vehicles")
    public ResponseEntity<ApiResponse> acceptVehicles(@Valid @RequestBody VehiclesRequest request) {
        try {
            vehicleService.saveVehicles(request.getVehicles());
            return ResponseEntity.ok(new ApiResponse("Vehicle details accepted.", "success"));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new ApiResponse("Error accepting vehicles: " + e.getMessage(), "error"));
        }
    }
    
    /**
     * GET /api/dispatch/plan
     * Retrieve optimized dispatch plan
     */
    @GetMapping("/plan")
    public ResponseEntity<DispatchPlanResponse> getDispatchPlan() {
        try {
            DispatchPlanResponse response = dispatchService.generateDispatchPlan();
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    /**
     * POST /api/dispatch/plan/regenerate
     * Regenerate dispatch plan
     */
    @PostMapping("/plan/regenerate")
    public ResponseEntity<DispatchPlanResponse> regenerateDispatchPlan() {
        try {
            DispatchPlanResponse response = dispatchService.regenerateDispatchPlan();
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    /**
     * GET /api/dispatch/orders
     * Get all orders
     */
    @GetMapping("/orders")
    public ResponseEntity<?> getAllOrders() {
        try {
            return ResponseEntity.ok(orderService.getAllOrders());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ApiResponse("Error retrieving orders: " + e.getMessage(), "error"));
        }
    }
    
    /**
     * GET /api/dispatch/vehicles
     * Get all vehicles
     */
    @GetMapping("/vehicles")
    public ResponseEntity<?> getAllVehicles() {
        try {
            return ResponseEntity.ok(vehicleService.getAllVehicles());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ApiResponse("Error retrieving vehicles: " + e.getMessage(), "error"));
        }
    }
    
    /**
     * GET /api/dispatch/orders/unassigned
     * Get unassigned orders
     */
    @GetMapping("/orders/unassigned")
    public ResponseEntity<?> getUnassignedOrders() {
        try {
            return ResponseEntity.ok(orderService.getUnassignedOrders());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ApiResponse("Error retrieving unassigned orders: " + e.getMessage(), "error"));
        }
    }
    
    /**
     * GET /api/dispatch/orders/priority/{priority}
     * Get orders by priority
     */
    @GetMapping("/orders/priority/{priority}")
    public ResponseEntity<?> getOrdersByPriority(@PathVariable String priority) {
        try {
            return ResponseEntity.ok(orderService.getOrdersByPriority(priority));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                .body(new ApiResponse("Invalid priority: " + e.getMessage(), "error"));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ApiResponse("Error retrieving orders: " + e.getMessage(), "error"));
        }
    }
    
    /**
     * GET /api/dispatch/vehicles/{vehicleId}/orders
     * Get orders assigned to a specific vehicle
     */
    @GetMapping("/vehicles/{vehicleId}/orders")
    public ResponseEntity<?> getOrdersByVehicle(@PathVariable String vehicleId) {
        try {
            return ResponseEntity.ok(orderService.getOrdersByVehicle(vehicleId));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ApiResponse("Error retrieving vehicle orders: " + e.getMessage(), "error"));
        }
    }
    
    /**
     * DELETE /api/dispatch/reset
     * Reset all assignments
     */
    @DeleteMapping("/reset")
    public ResponseEntity<ApiResponse> resetAllAssignments() {
        try {
            orderService.resetAllAssignments();
            vehicleService.resetAllVehicles();
            return ResponseEntity.ok(new ApiResponse("All assignments reset successfully.", "success"));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ApiResponse("Error resetting assignments: " + e.getMessage(), "error"));
        }
    }
}
