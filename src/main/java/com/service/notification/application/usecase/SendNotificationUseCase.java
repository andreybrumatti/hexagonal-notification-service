package com.service.notification.application.usecase;

import com.service.notification.domain.enums.TypeNotification;
import com.service.notification.domain.model.Notification;

public interface SendNotificationUseCase {
    Notification send(String recipient, String message, TypeNotification typeNotification);
}