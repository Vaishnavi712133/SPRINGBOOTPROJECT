package com.examly.springapp.controller;

import com.examly.springapp.model.PurchaseOrder;
import com.examly.springapp.service.PurchaseOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/purchase-orders")
public class PurchaseOrderController {

    @Autowired
    private PurchaseOrderService purchaseOrderService;

    // ✅ POST
    @PostMapping
    public ResponseEntity<PurchaseOrder> addPurchaseOrder(
            @RequestBody PurchaseOrder purchaseOrder) {
        PurchaseOrder po = purchaseOrderService.addPurchaseOrder(purchaseOrder);
        return new ResponseEntity<>(po, HttpStatus.CREATED);
    }

    // ✅ GET ALL
    @GetMapping
    public ResponseEntity<List<PurchaseOrder>> getAllPurchaseOrders() {
        List<PurchaseOrder> orders = purchaseOrderService.getAllPurchaseOrders();
        if (orders == null) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(orders, HttpStatus.OK);
    }

    // ✅ GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<PurchaseOrder> getPurchaseOrderById(
            @PathVariable Long id) {
        PurchaseOrder po = purchaseOrderService.getPurchaseOrderById(id);
        if (po == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(po, HttpStatus.OK);
    }

    // ✅ PUT
    @PutMapping("/{id}")
    public ResponseEntity<PurchaseOrder> updatePurchaseOrder(
            @PathVariable Long id,
            @RequestBody PurchaseOrder purchaseOrder) {
        PurchaseOrder po =
                purchaseOrderService.updatePurchaseOrder(id, purchaseOrder);
        if (po == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(po, HttpStatus.OK);
    }

    // ✅ DELETE (ONLY ADDITION)
   @DeleteMapping("/{id}")
public ResponseEntity<Void> deletePurchaseOrder(@PathVariable Long id) {
    purchaseOrderService.deletePurchaseOrder(id);
    return new ResponseEntity<>(HttpStatus.NO_CONTENT);
}

}

