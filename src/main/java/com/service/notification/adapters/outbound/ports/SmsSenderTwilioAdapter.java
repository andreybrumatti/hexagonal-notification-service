package com.service.notification.adapters.outbound.ports;

import com.service.notification.domain.model.Notification;
import com.service.notification.domain.ports.NotificationOutputPort;
import org.springframework.stereotype.Component;

@Component("SMS")
public class SmsSenderTwilioAdapter implements NotificationOutputPort {
    @Override
    public void dispatch(Notification notification) throws Exception {

    }
}