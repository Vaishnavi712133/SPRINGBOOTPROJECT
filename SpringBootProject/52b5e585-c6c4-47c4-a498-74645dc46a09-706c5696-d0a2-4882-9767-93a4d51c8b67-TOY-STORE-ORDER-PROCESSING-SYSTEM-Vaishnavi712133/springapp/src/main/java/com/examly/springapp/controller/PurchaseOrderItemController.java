
package com.examly.springapp.controller;

import com.examly.springapp.model.PurchaseOrderItem;
import com.examly.springapp.service.PurchaseOrderItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/purchase-order-items")
public class PurchaseOrderItemController {

    @Autowired
    private PurchaseOrderItemService purchaseOrderItemService;

    // 4.2.1 Add Purchase Order Item
    @PostMapping
    public ResponseEntity<PurchaseOrderItem> addPurchaseOrderItem(
            @RequestBody PurchaseOrderItem purchaseOrderItem) {

        PurchaseOrderItem savedItem =
                purchaseOrderItemService.addPurchaseOrderItem(purchaseOrderItem);

        return new ResponseEntity<>(savedItem, HttpStatus.CREATED);
    }

    // 4.2.2 Get Items by Purchase Order ID
    @GetMapping("/order/{orderId}")
    public ResponseEntity<List<PurchaseOrderItem>> getItemsByPurchaseOrderId(
            @PathVariable Long orderId) {

        List<PurchaseOrderItem> items =
                purchaseOrderItemService.getPurchaseOrderItemsByOrderId(orderId);

        if (items == null || items.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }

        return new ResponseEntity<>(items, HttpStatus.OK);
    }
}
