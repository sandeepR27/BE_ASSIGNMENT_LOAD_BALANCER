package com.dispatch.dto;

import java.util.List;

public class DispatchPlanResponse {
    
    private List<VehicleDispatchPlan> dispatchPlan;
    
    // Default constructor
    public DispatchPlanResponse() {}
    
    // Constructor with all fields
    public DispatchPlanResponse(List<VehicleDispatchPlan> dispatchPlan) {
        this.dispatchPlan = dispatchPlan;
    }
    
    // Getters and Setters
    public List<VehicleDispatchPlan> getDispatchPlan() {
        return dispatchPlan;
    }
    
    public void setDispatchPlan(List<VehicleDispatchPlan> dispatchPlan) {
        this.dispatchPlan = dispatchPlan;
    }
}
