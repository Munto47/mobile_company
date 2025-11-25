package com.mobilecompany.notification.model.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class NotificationRequest {
    @NotNull(message = "客户ID不能为空")
    private Long customerId;
    @NotBlank(message = "渠道不能为空")
    private String channel;
    @NotBlank(message = "内容不能为空")
    private String content;
}