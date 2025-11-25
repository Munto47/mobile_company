package com.mobilecompany.notification.service;

import java.util.List;
import com.mobilecompany.notification.model.dto.*;

public interface NotificationService {
    NotificationResponse sendNotification(NotificationRequest request);
    NotificationResponse getNotification(Long notificationId);
}