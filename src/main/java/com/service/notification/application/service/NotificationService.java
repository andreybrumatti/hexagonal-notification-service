package com.service.notification.application.service;

import com.service.notification.application.usecase.SendNotificationUseCase;
import com.service.notification.domain.enums.TypeNotification;
import com.service.notification.domain.model.Notification;
import com.service.notification.domain.ports.NotificationOutputPort;
import lombok.extern.slf4j.Slf4j;

import java.util.HashMap;
import java.util.Map;

@Slf4j
public class NotificationService implements SendNotificationUseCase {

    private final Map<String, NotificationOutputPort> notificationOutputPortMap = new HashMap<>();

    public NotificationService(Map<String, NotificationOutputPort> notificationOutputPortMap) {
        this.notificationOutputPortMap.putAll(notificationOutputPortMap);
    }

    @Override
    public Notification send(String recipient, String message, TypeNotification typeNotification) {

        NotificationOutputPort notificationOutputPortOfType = notificationOutputPortMap.get(typeNotification.name());

        Notification notification = Notification.createNotification(
            recipient,
            message,
            typeNotification
        );

        try {
            notificationOutputPortOfType.dispatch(notification);
        } catch (Exception e) {
            log.error("Failed to send notification to {}: {}", recipient, e.getMessage());
        }

        return notification;
    }
}