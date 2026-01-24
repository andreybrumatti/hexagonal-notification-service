package com.service.notification.adapters.inbound.dto;

import com.service.notification.domain.enums.TypeNotification;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record NotificationRequestDTO(
        @Size(max = 100, message = "Recipient cannot exceed 100 characters")
        @NotBlank(message = "Recipient cannot be blank")
        @Pattern(
                regexp = "^([\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}|\\+55[1-9][1-9]9[2-9]\\d{7})$",
                message = "Recipient must be a valid email or a Brazilian phone number (+5528999999999)"
        )
        String recipient,

        @Size(max = 500, message = "Message cannot exceed 500 characters")
        @NotBlank(message = "Message cannot be blank")
        String message,

        @NotNull(message = "Type of notification must be provided")
        TypeNotification typeNotification
) {}