package com.examly.springapp.service;

import com.examly.springapp.model.Order;

public interface OrderService {
    Order createOrder(Long userId, Long productId, Integer quantity);
}
