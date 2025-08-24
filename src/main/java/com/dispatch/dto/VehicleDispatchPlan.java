package com.dispatch.dto;

import java.util.List;

public class VehicleDispatchPlan {
    
    private String vehicleId;
    private Integer totalLoad;
    private String totalDistance;
    private List<OrderInfo> assignedOrders;
    
    // Default constructor
    public VehicleDispatchPlan() {}
    
    // Constructor with all fields
    public VehicleDispatchPlan(String vehicleId, Integer totalLoad, String totalDistance, 
                              List<OrderInfo> assignedOrders) {
        this.vehicleId = vehicleId;
        this.totalLoad = totalLoad;
        this.totalDistance = totalDistance;
        this.assignedOrders = assignedOrders;
    }
    
    // Getters and Setters
    public String getVehicleId() {
        return vehicleId;
    }
    
    public void setVehicleId(String vehicleId) {
        this.vehicleId = vehicleId;
    }
    
    public Integer getTotalLoad() {
        return totalLoad;
    }
    
    public void setTotalLoad(Integer totalLoad) {
        this.totalLoad = totalLoad;
    }
    
    public String getTotalDistance() {
        return totalDistance;
    }
    
    public void setTotalDistance(String totalDistance) {
        this.totalDistance = totalDistance;
    }
    
    public List<OrderInfo> getAssignedOrders() {
        return assignedOrders;
    }
    
    public void setAssignedOrders(List<OrderInfo> assignedOrders) {
        this.assignedOrders = assignedOrders;
    }
}
