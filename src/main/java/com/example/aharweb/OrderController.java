package com.example.aharweb;

import com.example.aharweb.entity.CustomerOrder;
import com.example.aharweb.service.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public ResponseEntity<?> placeOrder(@RequestBody CustomerOrder order) {
        try {
            CustomerOrder savedOrder = orderService.saveOrder(order);

            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(java.util.Map.of(
                            "message", "Order placed successfully!",
                            "orderId", savedOrder.getOrderId()
                    ));

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(java.util.Map.of("error", e.getMessage()));

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(java.util.Map.of(
                            "error", "Could not save order. Please try again."
                    ));
        }
    }
}
