package com.examly.springapp.controller;   // MUST be a sub-package of com.examly.springapp

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import com.examly.springapp.model.Order;
import com.examly.springapp.service.OrderService;
import java.util.Map;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping
    public ResponseEntity<Order> createOrder(@RequestBody Map<String, Object> request) {
        Long userId = Long.valueOf(request.get("userId").toString());
        Long productId = Long.valueOf(request.get("productId").toString());
        Integer quantity = Integer.valueOf(request.get("quantity").toString());

        Order order = orderService.createOrder(userId, productId, quantity);
        return new ResponseEntity<>(order, HttpStatus.CREATED);
    }
}
