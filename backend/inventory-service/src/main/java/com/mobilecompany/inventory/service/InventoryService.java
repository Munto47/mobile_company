package com.mobilecompany.inventory.service;

import java.util.List;
import com.mobilecompany.inventory.model.dto.*;

public interface InventoryService {
    InventoryItemResponse upsertItem(InventoryItemRequest request);
    InventoryItemResponse getItem(String sku);
}