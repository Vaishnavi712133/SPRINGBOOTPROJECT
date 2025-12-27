package com.examly.springapp.service;

import com.examly.springapp.model.PurchaseOrder;
import com.examly.springapp.repository.PurchaseOrderRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PurchaseOrderServiceImpl implements PurchaseOrderService {

    @Autowired
    private PurchaseOrderRepo purchaseOrderRepo;

    // CREATE
    @Override
    public PurchaseOrder addPurchaseOrder(PurchaseOrder purchaseOrder) {
        return purchaseOrderRepo.save(purchaseOrder);
    }

    // READ ALL
    @Override
    public List<PurchaseOrder> getAllPurchaseOrders() {
        return purchaseOrderRepo.findAll(); // returns empty list if none
    }

    // READ ONE
    @Override
    public PurchaseOrder getPurchaseOrderById(Long id) {
        return purchaseOrderRepo.findById(id).orElse(null);
    }

    // UPDATE
    @Override
    public PurchaseOrder updatePurchaseOrder(Long id, PurchaseOrder purchaseOrder) {
        Optional<PurchaseOrder> existing = purchaseOrderRepo.findById(id);
        if (existing.isPresent()) {
            PurchaseOrder po = existing.get();
            po.setOrderNumber(purchaseOrder.getOrderNumber());
            po.setOrderDate(purchaseOrder.getOrderDate());
            po.setStatus(purchaseOrder.getStatus());
            po.setSupplier(purchaseOrder.getSupplier());
            return purchaseOrderRepo.save(po);
        }
        return null; // not found
    }

    // DELETE
    @Override
    public boolean deletePurchaseOrder(Long id) {
        if (purchaseOrderRepo.existsById(id)) {
            purchaseOrderRepo.deleteById(id);
            return true;
        }
        return false;
    }
}
