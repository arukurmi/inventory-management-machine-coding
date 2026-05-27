package com.aryansh.machinecoding.controller;

import com.aryansh.machinecoding.dto.InventoryRequest;
import com.aryansh.machinecoding.dto.InventoryResponse;
import com.aryansh.machinecoding.service.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/inventory")
public class InventoryController {
    private final InventoryService inventoryService;
    @Autowired
    public InventoryController(InventoryService inventoryService){
        this.inventoryService = inventoryService;
    }

    @PostMapping("/add")
    public ResponseEntity<InventoryResponse> addInventory(@RequestBody InventoryRequest request){
        int updateQuantity = inventoryService.addInventory(request.getProductId(), request.getQuantity());
        return ResponseEntity.ok(new InventoryResponse(request.getProductId(), updateQuantity));
    }

    @PostMapping("/deduct")
    public ResponseEntity<InventoryResponse> deductInventory(@RequestBody InventoryRequest request){
        boolean quantityDeducted = inventoryService.deductInventory(request.getProductId(), request.getQuantity());
        if(!quantityDeducted){
            throw new IllegalArgumentException("Quantities deducted are more than existing");
        }
        return ResponseEntity.ok(new InventoryResponse(request.getProductId(), request.getQuantity()));
    }

    @GetMapping("/{productid}")
    public ResponseEntity<InventoryResponse> getInventory(String productId){
        int quantity = inventoryService.getInventory(productId);
        return ResponseEntity.ok(new InventoryResponse(productId, quantity));
    }
}
