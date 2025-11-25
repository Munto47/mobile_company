package com.mobilecompany.servicerequest.model.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDateTime;
import lombok.Data;

@Data
@TableName("repair_request")
public class RepairTicketEntity {

    @TableId(type = IdType.AUTO)
    private Long id;
    private Long accountId;
    private String deviceModel;
    private String description;
    private String status;
    private String assignedEngineer;
    private LocalDateTime createdAt;
}
