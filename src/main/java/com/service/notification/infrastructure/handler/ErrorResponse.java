package com.service.notification.infrastructure.handler;

public record ErrorResponse(
        java.time.LocalDateTime timestamp,
        int status,
        String error,
        String message,
        String path
) {}
