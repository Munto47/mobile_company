package com.mobilecompany.inventory.model.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDateTime;
import lombok.Data;

@Data
@TableName("inventory_item")
public class InventoryItemEntity {

    @TableId(type = IdType.INPUT)
    private String sku;
    private String name;
    private Integer quantity;
    private LocalDateTime updatedAt;
}
