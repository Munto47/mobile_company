package com.mobilecompany.notification.controller;

import java.util.List;

import com.mobilecompany.common.model.ApiResponse;
import com.mobilecompany.notification.model.dto.*;
import com.mobilecompany.notification.service.NotificationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/notifications")
@Validated
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;

    @PostMapping
    public ApiResponse<NotificationResponse> send(@Valid @RequestBody NotificationRequest request) {
        return ApiResponse.success(notificationService.sendNotification(request));
    }

    @GetMapping("/{notificationId}")
    public ApiResponse<NotificationResponse> detail(@PathVariable Long notificationId) {
        return ApiResponse.success(notificationService.getNotification(notificationId));
    }

}
