package com.dispatch.service;

import com.dispatch.dto.OrderRequest;
import com.dispatch.model.Order;
import com.dispatch.model.Priority;
import com.dispatch.repository.OrderRepository;
import com.dispatch.service.impl.OrderServiceImpl;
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
class OrderServiceTest {
    
    @Mock
    private OrderRepository orderRepository;
    
    @InjectMocks
    private OrderServiceImpl orderService;
    
    private OrderRequest orderRequest;
    private Order order;
    
    @BeforeEach
    void setUp() {
        orderRequest = new OrderRequest(
            "ORD001",
            new BigDecimal("12.9716"),
            new BigDecimal("77.5946"),
            "MG Road, Bangalore, Karnataka, India",
            10,
            Priority.HIGH
        );
        
        order = new Order(
            "ORD001",
            new BigDecimal("12.9716"),
            new BigDecimal("77.5946"),
            "MG Road, Bangalore, Karnataka, India",
            10,
            Priority.HIGH
        );
    }
    
    @Test
    void testSaveOrder() {
        when(orderRepository.save(any(Order.class))).thenReturn(order);
        
        Order result = orderService.saveOrder(orderRequest);
        
        assertNotNull(result);
        assertEquals("ORD001", result.getOrderId());
        assertEquals(Priority.HIGH, result.getPriority());
        assertEquals(10, result.getPackageWeight());
        verify(orderRepository).save(any(Order.class));
    }
    
    @Test
    void testSaveOrders() {
        List<OrderRequest> requests = Arrays.asList(orderRequest);
        List<Order> orders = Arrays.asList(order);
        
        when(orderRepository.saveAll(any())).thenReturn(orders);
        
        List<Order> result = orderService.saveOrders(requests);
        
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("ORD001", result.get(0).getOrderId());
        verify(orderRepository).saveAll(any());
    }
    
    @Test
    void testGetAllOrders() {
        List<Order> orders = Arrays.asList(order);
        when(orderRepository.findAll()).thenReturn(orders);
        
        List<Order> result = orderService.getAllOrders();
        
        assertNotNull(result);
        assertEquals(1, result.size());
        verify(orderRepository).findAll();
    }
    
    @Test
    void testGetUnassignedOrders() {
        List<Order> orders = Arrays.asList(order);
        when(orderRepository.findByIsAssignedFalse()).thenReturn(orders);
        
        List<Order> result = orderService.getUnassignedOrders();
        
        assertNotNull(result);
        assertEquals(1, result.size());
        verify(orderRepository).findByIsAssignedFalse();
    }
    
    @Test
    void testGetOrdersByPriority() {
        List<Order> orders = Arrays.asList(order);
        when(orderRepository.findByPriorityOrderByOrderId(Priority.HIGH)).thenReturn(orders);
        
        List<Order> result = orderService.getOrdersByPriority("HIGH");
        
        assertNotNull(result);
        assertEquals(1, result.size());
        verify(orderRepository).findByPriorityOrderByOrderId(Priority.HIGH);
    }
    
    @Test
    void testGetOrdersByPriorityInvalid() {
        assertThrows(IllegalArgumentException.class, () -> {
            orderService.getOrdersByPriority("INVALID");
        });
    }
    
    @Test
    void testGetOrdersByVehicle() {
        List<Order> orders = Arrays.asList(order);
        when(orderRepository.findByAssignedVehicleId("VEH001")).thenReturn(orders);
        
        List<Order> result = orderService.getOrdersByVehicle("VEH001");
        
        assertNotNull(result);
        assertEquals(1, result.size());
        verify(orderRepository).findByAssignedVehicleId("VEH001");
    }
    
    @Test
    void testResetAllAssignments() {
        doNothing().when(orderRepository).resetAllAssignments();
        
        orderService.resetAllAssignments();
        
        verify(orderRepository).resetAllAssignments();
    }
    
    @Test
    void testAssignOrderToVehicle() {
        doNothing().when(orderRepository).assignOrderToVehicle("ORD001", "VEH001");
        
        orderService.assignOrderToVehicle("ORD001", "VEH001");
        
        verify(orderRepository).assignOrderToVehicle("ORD001", "VEH001");
    }
}
