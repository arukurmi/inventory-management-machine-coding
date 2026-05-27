package com.aryansh.machinecoding.service;

import org.springframework.stereotype.Service;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class InventoryService {
    private final ConcurrentHashMap<String, AtomicInteger> inventoryMap = new ConcurrentHashMap<>();
    public int addInventory(String productId, int quantity){
        if(quantity <= 0){
            return 0;
        }
        AtomicInteger currentInventory = inventoryMap.computeIfAbsent(productId, id -> new AtomicInteger(0));
        int updatedQuantity = currentInventory.addAndGet(quantity);

        System.out.println("Inventory Added to productid" + productId + " . Quantity added " + updatedQuantity);
        return updatedQuantity;
    }

    public int getInventory(String productId){
        AtomicInteger currentInventory = inventoryMap.get(productId);
        if(currentInventory == null) return 0;
        return currentInventory.get();
    }

    public boolean deductInventory(String productId, int quantity){
        if(quantity <= 0){
            return false;
        }
        AtomicInteger currentInventory = inventoryMap.get(productId);
        if(currentInventory == null) return false;
        if(currentInventory.get() < quantity){
            return false;
        }
        currentInventory.compareAndSet(currentInventory.get(), currentInventory.get() - quantity);
        System.out.println("Inventory Deducted to productid" + productId + " . Quantity Deducted " + (currentInventory.get() - quantity));
        return true;
    }
}
