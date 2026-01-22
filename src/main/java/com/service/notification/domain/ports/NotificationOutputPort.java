package com.service.notification.domain.ports;

import com.service.notification.domain.model.Notification;

public interface NotificationOutputPort {
    void dispatch(Notification notification) throws Exception;
}