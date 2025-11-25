package com.mobilecompany.notification.service.impl;

import com.mobilecompany.common.constants.ErrorCode;
import com.mobilecompany.common.exception.BusinessException;
import com.mobilecompany.notification.model.dto.NotificationRequest;
import com.mobilecompany.notification.model.dto.NotificationResponse;
import com.mobilecompany.notification.model.entity.NotificationLogEntity;
import com.mobilecompany.notification.repository.NotificationLogMapper;
import com.mobilecompany.notification.service.NotificationService;
import java.time.LocalDateTime;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class NotificationServiceImpl implements NotificationService {

    private final NotificationLogMapper notificationLogMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public NotificationResponse sendNotification(NotificationRequest request) {
        NotificationLogEntity entity = new NotificationLogEntity();
        entity.setCustomerId(request.getCustomerId());
        entity.setChannel(request.getChannel());
        entity.setContent(request.getContent());
        entity.setStatus("SENT");
        entity.setCreatedAt(LocalDateTime.now());
        notificationLogMapper.insert(entity);
        return toResponse(entity);
    }

    @Override
    public NotificationResponse getNotification(Long notificationId) {
        NotificationLogEntity entity = notificationLogMapper.selectById(notificationId);
        if (entity == null) {
            throw new BusinessException(ErrorCode.NOT_FOUND);
        }
        return toResponse(entity);
    }

    private NotificationResponse toResponse(NotificationLogEntity entity) {
        NotificationResponse response = new NotificationResponse();
        response.setNotificationId(entity.getId());
        response.setChannel(entity.getChannel());
        response.setStatus(entity.getStatus());
        return response;
    }
}
