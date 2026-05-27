package com.aryansh.machinecoding.dto;

public record InventoryResponse(String productId, int quantity) {
    public InventoryResponse(String productId, int quantity) {
        this.productId = productId;
        this.quantity = quantity;
        System.out.println("productId: " + productId + "quantity: " + quantity);
    }
}
