package com.dispatch.controller;

import com.dispatch.dto.OrderRequest;
import com.dispatch.dto.OrdersRequest;
import com.dispatch.dto.VehicleRequest;
import com.dispatch.dto.VehiclesRequest;
import com.dispatch.model.Priority;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureWebMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import java.math.BigDecimal;
import java.util.Arrays;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureWebMvc
@ActiveProfiles("test")
class DispatchControllerIntegrationTest {
    
    @Autowired
    private WebApplicationContext webApplicationContext;
    
    @Autowired
    private ObjectMapper objectMapper;
    
    private MockMvc mockMvc;
    
    @Test
    void testAcceptOrders() throws Exception {
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
        
        OrderRequest orderRequest = new OrderRequest(
            "ORD001",
            new BigDecimal("28.6139"),
            new BigDecimal("77.2090"),
            "Connaught Place, Delhi, India",
            15,
            Priority.HIGH
        );
        
        OrdersRequest ordersRequest = new OrdersRequest(Arrays.asList(orderRequest));
        
        mockMvc.perform(post("/api/dispatch/orders")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(ordersRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Delivery orders accepted."))
                .andExpect(jsonPath("$.status").value("success"));
    }
    
    @Test
    void testAcceptVehicles() throws Exception {
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
        
        VehicleRequest vehicleRequest = new VehicleRequest(
            "VEH001",
            100,
            new BigDecimal("28.7041"),
            new BigDecimal("77.1025"),
            "Karol Bagh, Delhi, India"
        );
        
        VehiclesRequest vehiclesRequest = new VehiclesRequest(Arrays.asList(vehicleRequest));
        
        mockMvc.perform(post("/api/dispatch/vehicles")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(vehiclesRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Vehicle details accepted."))
                .andExpect(jsonPath("$.status").value("success"));
    }
    
    @Test
    void testGetDispatchPlan() throws Exception {
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
        
        // First add some orders and vehicles
        OrderRequest orderRequest = new OrderRequest(
            "ORD001",
            new BigDecimal("28.6139"),
            new BigDecimal("77.2090"),
            "Connaught Place, Delhi, India",
            15,
            Priority.HIGH
        );
        
        VehicleRequest vehicleRequest = new VehicleRequest(
            "VEH001",
            100,
            new BigDecimal("28.7041"),
            new BigDecimal("77.1025"),
            "Karol Bagh, Delhi, India"
        );
        
        OrdersRequest ordersRequest = new OrdersRequest(Arrays.asList(orderRequest));
        VehiclesRequest vehiclesRequest = new VehiclesRequest(Arrays.asList(vehicleRequest));
        
        mockMvc.perform(post("/api/dispatch/orders")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(ordersRequest)));
        
        mockMvc.perform(post("/api/dispatch/vehicles")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(vehiclesRequest)));
        
        // Now get the dispatch plan
        mockMvc.perform(get("/api/dispatch/plan"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.dispatchPlan").exists());
    }
    
    @Test
    void testGetAllOrders() throws Exception {
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
        
        mockMvc.perform(get("/api/dispatch/orders"))
                .andExpect(status().isOk());
    }
    
    @Test
    void testGetAllVehicles() throws Exception {
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
        
        mockMvc.perform(get("/api/dispatch/vehicles"))
                .andExpect(status().isOk());
    }
    
    @Test
    void testGetUnassignedOrders() throws Exception {
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
        
        mockMvc.perform(get("/api/dispatch/orders/unassigned"))
                .andExpect(status().isOk());
    }
    
    @Test
    void testGetOrdersByPriority() throws Exception {
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
        
        mockMvc.perform(get("/api/dispatch/orders/priority/HIGH"))
                .andExpect(status().isOk());
    }
    
    @Test
    void testGetOrdersByInvalidPriority() throws Exception {
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
        
        mockMvc.perform(get("/api/dispatch/orders/priority/INVALID"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value("error"));
    }
    
    @Test
    void testResetAllAssignments() throws Exception {
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
        
        mockMvc.perform(delete("/api/dispatch/reset"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("All assignments reset successfully."))
                .andExpect(jsonPath("$.status").value("success"));
    }
    
    @Test
    void testValidationError() throws Exception {
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
        
        // Create invalid order request (missing required fields)
        OrderRequest invalidOrder = new OrderRequest();
        invalidOrder.setOrderId("ORD001");
        // Missing other required fields
        
        OrdersRequest ordersRequest = new OrdersRequest(Arrays.asList(invalidOrder));
        
        mockMvc.perform(post("/api/dispatch/orders")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(ordersRequest)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value("error"));
    }
}
