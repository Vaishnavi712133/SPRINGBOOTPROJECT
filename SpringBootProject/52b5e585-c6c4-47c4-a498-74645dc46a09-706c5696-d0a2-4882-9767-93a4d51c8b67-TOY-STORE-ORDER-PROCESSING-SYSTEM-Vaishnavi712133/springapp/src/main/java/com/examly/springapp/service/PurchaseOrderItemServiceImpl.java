package com.examly.springapp.service;

import com.examly.springapp.model.PurchaseOrderItem;
import com.examly.springapp.model.PurchaseOrder;
import com.examly.springapp.repository.PurchaseOrderItemRepo;
import com.examly.springapp.repository.PurchaseOrderRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PurchaseOrderItemServiceImpl implements PurchaseOrderItemService {

    @Autowired
    private PurchaseOrderItemRepo itemRepo;

    @Autowired
    private PurchaseOrderRepo orderRepo;

    // CREATE
    @Override
    public PurchaseOrderItem addPurchaseOrderItem(PurchaseOrderItem item) {
        return itemRepo.save(item);
    }

    // READ by PurchaseOrder ID
    @Override
    public List<PurchaseOrderItem> getPurchaseOrderItemsByOrderId(Long orderId) {
        Optional<PurchaseOrder> order = orderRepo.findById(orderId);
        return order.map(itemRepo::findByPurchaseOrder).orElse(List.of());
    }

    // UPDATE
    @Override
    public PurchaseOrderItem updatePurchaseOrderItem(Long id, PurchaseOrderItem item) {
        Optional<PurchaseOrderItem> existing = itemRepo.findById(id);
        if (existing.isPresent()) {
            PurchaseOrderItem poItem = existing.get();
            poItem.setQuantity(item.getQuantity());
            poItem.setUnitPrice(item.getUnitPrice());
            poItem.setProduct(item.getProduct());
            poItem.setPurchaseOrder(item.getPurchaseOrder());
            return itemRepo.save(poItem);
        }
        return null;
    }

    // DELETE
    @Override
    public boolean deletePurchaseOrderItem(Long id) {
        if (itemRepo.existsById(id)) {
            itemRepo.deleteById(id);
            return true;
        }
        return false;
    }
}
