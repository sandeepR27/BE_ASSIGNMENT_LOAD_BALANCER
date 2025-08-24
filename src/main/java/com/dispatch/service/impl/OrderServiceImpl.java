package com.dispatch.service.impl;

import com.dispatch.dto.OrderRequest;
import com.dispatch.model.Order;
import com.dispatch.model.Priority;
import com.dispatch.repository.OrderRepository;
import com.dispatch.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class OrderServiceImpl implements OrderService {
    
    @Autowired
    private OrderRepository orderRepository;
    
    @Override
    public Order saveOrder(OrderRequest orderRequest) {
        Order order = new Order(
            orderRequest.getOrderId(),
            orderRequest.getLatitude(),
            orderRequest.getLongitude(),
            orderRequest.getAddress(),
            orderRequest.getPackageWeight(),
            orderRequest.getPriority()
        );
        return orderRepository.save(order);
    }
    
    @Override
    public List<Order> saveOrders(List<OrderRequest> orderRequests) {
        List<Order> orders = orderRequests.stream()
            .map(this::saveOrder)
            .collect(Collectors.toList());
        return orderRepository.saveAll(orders);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Order> getUnassignedOrders() {
        return orderRepository.findByIsAssignedFalse();
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Order> getOrdersByPriority(String priority) {
        try {
            Priority priorityEnum = Priority.valueOf(priority.toUpperCase());
            return orderRepository.findByPriorityOrderByOrderId(priorityEnum);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid priority: " + priority);
        }
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Order> getOrdersByVehicle(String vehicleId) {
        return orderRepository.findByAssignedVehicleId(vehicleId);
    }
    
    @Override
    public void resetAllAssignments() {
        orderRepository.resetAllAssignments();
    }
    
    @Override
    public void assignOrderToVehicle(String orderId, String vehicleId) {
        orderRepository.assignOrderToVehicle(orderId, vehicleId);
    }
}
