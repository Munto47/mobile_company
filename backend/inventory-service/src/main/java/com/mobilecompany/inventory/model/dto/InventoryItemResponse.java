package com.mobilecompany.inventory.model.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class InventoryItemResponse {
    private String sku;
    private String name;
    private Integer quantity;
}