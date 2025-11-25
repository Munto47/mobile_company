package com.mobilecompany.notification.model.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDateTime;
import lombok.Data;

@Data
@TableName("notification_log")
public class NotificationLogEntity {

    @TableId(type = IdType.AUTO)
    private Long id;
    private Long customerId;
    private String channel;
    private String content;
    private String status;
    private LocalDateTime createdAt;
}
