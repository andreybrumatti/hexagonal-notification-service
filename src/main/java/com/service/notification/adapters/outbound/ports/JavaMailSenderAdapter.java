package com.service.notification.adapters.outbound.ports;

import com.service.notification.domain.model.Notification;
import com.service.notification.domain.ports.NotificationOutputPort;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

@Component("EMAIL")
public class JavaMailSenderAdapter implements NotificationOutputPort {

    private final JavaMailSender mailSender;

    public JavaMailSenderAdapter(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    @Value("${spring.mail.username}")
    private String fromEmail;

    @Override
    public void dispatch(Notification notification) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(notification.getRecipient());
        message.setFrom(fromEmail);
        message.setSubject("Notification");
        message.setText("Olá, " + notification.getMessage());
        mailSender.send(message);
    }
}
