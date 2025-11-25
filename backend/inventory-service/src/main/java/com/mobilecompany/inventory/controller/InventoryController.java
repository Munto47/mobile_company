package com.mobilecompany.inventory.controller;

import java.util.List;

import com.mobilecompany.common.model.ApiResponse;
import com.mobilecompany.inventory.model.dto.*;
import com.mobilecompany.inventory.service.InventoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/inventory")
@Validated
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService inventoryService;

    @PostMapping
    public ApiResponse<InventoryItemResponse> upsert(@Valid @RequestBody InventoryItemRequest request) {
        return ApiResponse.success(inventoryService.upsertItem(request));
    }

    @GetMapping("/{sku}")
    public ApiResponse<InventoryItemResponse> detail(@PathVariable String sku) {
        return ApiResponse.success(inventoryService.getItem(sku));
    }

}
