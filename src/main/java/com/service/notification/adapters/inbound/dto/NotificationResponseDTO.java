package com.service.notification.adapters.inbound.dto;

import com.service.notification.domain.enums.TypeNotification;

import java.time.LocalDateTime;

public record NotificationResponseDTO(
        Long id,
        String recipient,
        String message,
        TypeNotification typeMessage,
        LocalDateTime sentAt
) {}
