package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.exception.ResourceNotFoundException;
import com.examly.springapp.model.Order;
import com.examly.springapp.model.Product;
import com.examly.springapp.repository.OrderRepo;
import com.examly.springapp.repository.ProductRepo;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderRepo orderRepo;

    @Autowired
    private ProductRepo productRepo;

    @Override
    public Order createOrder(Long userId, Long productId, Integer quantity) {

        Product product = productRepo.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("User or Product not found"));

        if (product.getStockQuantity() < quantity) {
            throw new IllegalArgumentException("Insufficient stock for product");
        }

        // Reduce stock
        product.setStockQuantity(product.getStockQuantity() - quantity);
        productRepo.save(product);

        // Create order
        Order order = new Order();
        order.setUserId(userId);
        order.setProductId(productId);
        order.setQuantity(quantity);
        order.setTotalPrice(product.getPrice() * quantity);
        order.setStatus("Confirmed");

        return orderRepo.save(order);
    }
}
