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

    @GetMapping
    public ResponseEntity<List<PurchaseOrderItem>> getAllPurchaseOrderItems(){
        List<PurchaseOrderItem> purchaseOrderItems = purchaseOrderItemService.getAllPurchaseOrderItems();
        return ResponseEntity.ok(purchaseOrderItems);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PurchaseOrderItem> getPurchaseOrderItemById(@PathVariable Long id){
        PurchaseOrderItem purchaseOrderItem = purchaseOrderItemService.getPurchaseOrderItemById(id);
        if (purchaseOrderItem == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(purchaseOrderItem);
    }
    
    @GetMapping("/order/{orderId}")
    public ResponseEntity<List<PurchaseOrderItem>> getPurchaseOrderItemsByOrderId(@PathVariable Long orderId){
        List<PurchaseOrderItem> purchaseOrderItems = purchaseOrderItemService.getPurchaseOrderItemsByOrderId(orderId);
        return ResponseEntity.ok(purchaseOrderItems);
    }

    @PostMapping
    public ResponseEntity<PurchaseOrderItem> createPurchaseOrderItem(@RequestBody PurchaseOrderItem purchaseOrderItem){
        PurchaseOrderItem savedPurchaseOrderItem = purchaseOrderItemService.savePurchaseOrderItem(purchaseOrderItem);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedPurchaseOrderItem);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<PurchaseOrderItem> updatePurchaseOrderItem(@PathVariable Long id, @RequestBody PurchaseOrderItem purchaseOrderItem){
        PurchaseOrderItem updatedPurchaseOrderItem = purchaseOrderItemService.updatePurchaseOrderItem(id, purchaseOrderItem);
        return ResponseEntity.ok(updatedPurchaseOrderItem);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePurchaseOrderItem(@PathVariable Long id){
        purchaseOrderItemService.deletePurchaseOrderItem(id);
        return ResponseEntity.noContent().build();
    }
}
