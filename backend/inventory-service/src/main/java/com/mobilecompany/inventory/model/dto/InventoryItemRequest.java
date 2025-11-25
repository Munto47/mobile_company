package com.mobilecompany.inventory.model.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class InventoryItemRequest {
    @NotBlank(message = "SKU不能为空")
    private String sku;
    @NotBlank(message = "物料名称不能为空")
    private String name;
    @NotNull(message = "库存数量不能为空")
    private Integer quantity;
}