package com.examly.springapp.service;

import com.examly.springapp.model.CustomerReturn;
import com.examly.springapp.model.Product;
import com.examly.springapp.repository.CustomerReturnRepo;
import com.examly.springapp.repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerReturnServiceImpl implements CustomerReturnService {

    @Autowired
    private CustomerReturnRepo customerReturnRepo;

    @Autowired
    private ProductRepo productRepo;

    @Override
    public CustomerReturn addCustomerReturn(CustomerReturn customerReturn) {
        Long productId = customerReturn.getProduct().getProductId();
        Product product = productRepo.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        customerReturn.setProduct(product);
        return customerReturnRepo.save(customerReturn);
    }

    @Override
    public List<CustomerReturn> getAllCustomerReturns() {
        return customerReturnRepo.findAll();
    }

    @Override
    public CustomerReturn getCustomerReturnById(Long id) {
        return customerReturnRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer return not found"));
    }

    @Override
    public CustomerReturn updateCustomerReturn(Long id, CustomerReturn updated) {
        CustomerReturn existing = getCustomerReturnById(id);

        existing.setReturnDate(updated.getReturnDate());
        existing.setQuantity(updated.getQuantity());
        existing.setReason(updated.getReason());

        Long productId = updated.getProduct().getProductId();
        Product product = productRepo.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        existing.setProduct(product);

        return customerReturnRepo.save(existing);
    }

    @Override
    public void deleteCustomerReturn(Long id) {
        customerReturnRepo.deleteById(id);
    }
}
