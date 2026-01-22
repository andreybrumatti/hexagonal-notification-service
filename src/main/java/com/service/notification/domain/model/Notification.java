package com.service.notification.domain.model;

import com.service.notification.domain.enums.TypeNotification;

import java.security.SecureRandom;
import java.time.LocalDateTime;

public class Notification {

    private Long id;
    private String recipient;
    private String message;
    private TypeNotification typeNotification;
    private LocalDateTime sentAt;

    public Notification(Long id, String recipient, String message, TypeNotification typeNotification, LocalDateTime sentAt) {
        this.id = id;
        this.recipient = recipient;
        this.message = message;
        this.typeNotification = typeNotification;
        this.sentAt = sentAt;
    }

    public static Notification createNotification(String recipient, String message, TypeNotification typeNotification) {
        SecureRandom secureRandom = new SecureRandom();
        Long id = Math.abs(secureRandom.nextLong());

        return new Notification(
                id,
                recipient,
                message,
                typeNotification,
                LocalDateTime.now()
        );
    }

    public Long getId() {
        return id;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    public TypeNotification getTypeNotification() {
        return typeNotification;
    }

    public LocalDateTime getSentAt() {
        return sentAt;
    }
}
