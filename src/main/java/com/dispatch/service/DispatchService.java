package com.dispatch.service;

import com.dispatch.dto.DispatchPlanResponse;

public interface DispatchService {
    
    /**
     * Generate optimized dispatch plan
     */
    DispatchPlanResponse generateDispatchPlan();
    
    /**
     * Reset all assignments and regenerate plan
     */
    DispatchPlanResponse regenerateDispatchPlan();
}
