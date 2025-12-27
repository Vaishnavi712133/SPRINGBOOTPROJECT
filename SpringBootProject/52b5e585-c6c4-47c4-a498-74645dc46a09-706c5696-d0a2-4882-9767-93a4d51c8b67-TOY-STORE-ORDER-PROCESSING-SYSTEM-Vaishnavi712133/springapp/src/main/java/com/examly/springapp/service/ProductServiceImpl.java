// package com.examly.springapp.service;

// import java.util.List;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.stereotype.Service;

// import com.examly.springapp.model.Product;
// import com.examly.springapp.repository.ProductRepo;

// @Service
// public class ProductServiceImpl implements ProductService {

//     @Autowired
//     private ProductRepo productRepo;

//     @Override
//     public Product addProduct(Product product) {
//         return productRepo.save(product);
//     }

//     @Override
//     public List<Product> getAllProducts() {
//         return productRepo.findAll();
//     }

//     @Override
//     public Product getProductById(Long productId) {
//         return productRepo.findById(productId)
//                 .orElseThrow(() ->
//                         new RuntimeException("Product not found"));
//     }

//     @Override
//     public Product updateProduct(Long productId, Product product) {
//         Product existing = getProductById(productId);

//         existing.setProductName(product.getProductName());
//         existing.setDescription(product.getDescription());
//         existing.setPrice(product.getPrice());
//         existing.setStockQuantity(product.getStockQuantity());

//         return productRepo.save(existing);
//     }

//     @Override
//     public void deleteProduct(Long productId) {
//         productRepo.deleteById(productId);
//     }

package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.exception.ResourceNotFoundException;
import com.examly.springapp.model.Product;
import com.examly.springapp.repository.ProductRepo;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepo repo;

    @Override
    public Product addProduct(Product product) {
        return repo.save(product);
    }

    @Override
    public List<Product> getAllProducts() {
        return repo.findAll();
    }

    @Override
    public Product getProductById(Long productId) {
        return repo.findById(productId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Product not found"));
    }

    @Override
    public Product updateProduct(Long productId, Product product) {
        Product existing = repo.findById(productId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Product not found"));

        existing.setProductName(product.getProductName());
        existing.setDescription(product.getDescription());
        existing.setPrice(product.getPrice());
        existing.setStockQuantity(product.getStockQuantity());

        return repo.save(existing);
    }

    @Override
    public void deleteProduct(Long productId) {
        Product product = repo.findById(productId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Product not found"));

        repo.delete(product);
    }
}
