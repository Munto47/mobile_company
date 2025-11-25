package com.mobilecompany.customer.model.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDateTime;
import lombok.Data;

@Data
@TableName("account")
public class AccountEntity {

    @TableId(type = IdType.AUTO)
    private Long id;
    private Long customerId;
    private String planCode;
    private String status;
    private LocalDateTime activatedAt;
    private LocalDateTime createdAt;
}
