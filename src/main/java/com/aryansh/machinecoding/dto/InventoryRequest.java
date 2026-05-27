package com.aryansh.machinecoding.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class InventoryRequest {

    private String productId;
    private int quantity;

    public InventoryRequest() {
    }

}