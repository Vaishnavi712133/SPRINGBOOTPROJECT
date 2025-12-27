package com.examly.springapp.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "customer_return")  // Ensures table name matches in MySQL
public class CustomerReturn {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long customerReturnId;

    private LocalDate returnDate;

    private int quantity;

    private String reason;

    @ManyToOne
    @JoinColumn(name = "product_id", nullable = false)  // FK to product table
    private Product product;

    // Default constructor
    public CustomerReturn() {}

    // Constructor with fields
    public CustomerReturn(LocalDate returnDate, int quantity, String reason, Product product) {
        this.returnDate = returnDate;
        this.quantity = quantity;
        this.reason = reason;
        this.product = product;
    }

    // Getters and Setters
    public Long getCustomerReturnId() { return customerReturnId; }
    public void setCustomerReturnId(Long customerReturnId) { this.customerReturnId = customerReturnId; }

    public LocalDate getReturnDate() { return returnDate; }
    public void setReturnDate(LocalDate returnDate) { this.returnDate = returnDate; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }

    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }

    @Override
    public String toString() {
        return "CustomerReturn{" +
                "customerReturnId=" + customerReturnId +
                ", returnDate=" + returnDate +
                ", quantity=" + quantity +
                ", reason='" + reason + '\'' +
                ", product=" + product +
                '}';
    }
}
