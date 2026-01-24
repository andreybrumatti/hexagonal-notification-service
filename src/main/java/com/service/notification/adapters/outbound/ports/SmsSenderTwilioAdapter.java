package com.service.notification.adapters.outbound.ports;

import com.service.notification.domain.model.Notification;
import com.service.notification.domain.ports.NotificationOutputPort;
import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("SMS")
public class SmsSenderTwilioAdapter implements NotificationOutputPort {

    @Value("${twilio.account-sid}")
    private String accountSid;

    @Value("${twilio.auth-token}")
    private String authToken;

    @Value("${twilio.phone-number.from}")
    private String fromPhoneNumber;

    @PostConstruct
    public void init() {
        Twilio.init(accountSid, authToken);
    }

    @Override
    public void dispatch(Notification notification) {
        Message.creator(
                new com.twilio.type.PhoneNumber(notification.getRecipient()),
                new com.twilio.type.PhoneNumber(fromPhoneNumber),
                "Olá, " + notification.getMessage()
        ).create();
    }
}