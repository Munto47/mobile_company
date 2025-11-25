package com.mobilecompany.inventory.service.impl;

import com.mobilecompany.common.constants.ErrorCode;
import com.mobilecompany.common.exception.BusinessException;
import com.mobilecompany.inventory.model.dto.InventoryItemRequest;
import com.mobilecompany.inventory.model.dto.InventoryItemResponse;
import com.mobilecompany.inventory.model.entity.InventoryItemEntity;
import com.mobilecompany.inventory.repository.InventoryItemMapper;
import com.mobilecompany.inventory.service.InventoryService;
import java.time.LocalDateTime;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class InventoryServiceImpl implements InventoryService {

    private final InventoryItemMapper inventoryItemMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public InventoryItemResponse upsertItem(InventoryItemRequest request) {
        InventoryItemEntity entity = inventoryItemMapper.selectById(request.getSku());
        boolean isNew = false;
        if (entity == null) {
            entity = new InventoryItemEntity();
            entity.setSku(request.getSku());
            isNew = true;
        }
        entity.setName(request.getName());
        entity.setQuantity(request.getQuantity());
        entity.setUpdatedAt(LocalDateTime.now());
        if (isNew) {
            inventoryItemMapper.insert(entity);
        } else {
            inventoryItemMapper.updateById(entity);
        }
        return toResponse(entity);
    }

    @Override
    public InventoryItemResponse getItem(String sku) {
        InventoryItemEntity entity = inventoryItemMapper.selectById(sku);
        if (entity == null) {
            throw new BusinessException(ErrorCode.NOT_FOUND);
        }
        return toResponse(entity);
    }

    private InventoryItemResponse toResponse(InventoryItemEntity entity) {
        InventoryItemResponse response = new InventoryItemResponse();
        response.setSku(entity.getSku());
        response.setName(entity.getName());
        response.setQuantity(entity.getQuantity());
        return response;
    }
}
