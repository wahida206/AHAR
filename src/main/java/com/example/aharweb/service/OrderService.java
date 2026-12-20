package com.example.aharweb.service;

import java.time.LocalDateTime;
import java.util.List;

import com.example.aharweb.entity.CustomerOrder;
import com.example.aharweb.entity.OrderItem;
import com.example.aharweb.repository.CustomerOrderRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrderService {

    private final CustomerOrderRepository orderRepository;

    public OrderService(CustomerOrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    // Save New Order
    @Transactional
    public CustomerOrder saveOrder(CustomerOrder order) {

        if (order.getItems() == null || order.getItems().isEmpty()) {
            throw new IllegalArgumentException(
                    "Order must contain at least one item."
            );
        }

        if (order.getOrderId() == null || order.getOrderId().isBlank()) {
            throw new IllegalArgumentException("Order ID is required.");
        }

        if (orderRepository.findByOrderId(order.getOrderId()).isPresent()) {
            throw new IllegalArgumentException("This order ID already exists.");
        }

        for (OrderItem item : order.getItems()) {
            item.setOrder(order);
        }

        order.setOrderDate(LocalDateTime.now());

        if (order.getStatus() == null || order.getStatus().isBlank()) {
            order.setStatus("Pending");
        }

        return orderRepository.save(order);
    }

    // Get All Orders
    public List<CustomerOrder> getAllOrders() {
        return orderRepository.findAll();
    }

    // Update Order Status
    @Transactional
    public CustomerOrder updateOrderStatus(Long id, String status) {

        CustomerOrder order = orderRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Order not found.")
                );

        order.setStatus(status);

        return orderRepository.save(order);
    }
}
