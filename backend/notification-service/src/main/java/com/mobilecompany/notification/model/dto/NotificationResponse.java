package com.mobilecompany.notification.model.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class NotificationResponse {
    private Long notificationId;
    private String status;
    private String channel;
}