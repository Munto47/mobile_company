package com.mobilecompany.complaint.model.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDateTime;
import lombok.Data;

@Data
@TableName("complaint")
public class ComplaintEntity {

    @TableId(type = IdType.AUTO)
    private Long id;
    private Long customerId;
    private String category;
    private String content;
    private String status;
    private String resolution;
    private LocalDateTime createdAt;
}
