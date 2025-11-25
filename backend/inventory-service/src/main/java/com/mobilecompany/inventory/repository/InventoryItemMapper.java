package com.mobilecompany.inventory.repository;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.mobilecompany.inventory.model.entity.InventoryItemEntity;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface InventoryItemMapper extends BaseMapper<InventoryItemEntity> {
}
