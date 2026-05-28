package com.bai_02.controller;

import com.bai_02.model.Order;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1")
public class OrderController {
    @PostMapping("/orders")
    public Order createOrder(@RequestBody Order order) {
        order.setOrderId(UUID.randomUUID().toString());
        return order;
    }
}
