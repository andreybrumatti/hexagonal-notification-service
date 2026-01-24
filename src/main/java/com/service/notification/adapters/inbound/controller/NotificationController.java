package com.service.notification.adapters.inbound.controller;

import com.service.notification.adapters.inbound.dto.NotificationRequestDTO;
import com.service.notification.adapters.inbound.dto.NotificationResponseDTO;
import com.service.notification.application.usecase.SendNotificationUseCase;
import com.service.notification.domain.model.Notification;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/notifications")
public class NotificationController {

    private final SendNotificationUseCase sendNotificationUseCase;

    @PostMapping("/send")
    @ResponseStatus(HttpStatus.CREATED)
    public NotificationResponseDTO sendNotification(@Valid @RequestBody NotificationRequestDTO requestDTO) {

        Notification notification = sendNotificationUseCase.send(
                requestDTO.recipient(),
                requestDTO.message(),
                requestDTO.typeNotification()
        );

        return new NotificationResponseDTO(
                notification.getId(),
                notification.getRecipient(),
                notification.getMessage(),
                notification.getTypeNotification(),
                notification.getSentAt()
        );
    }
}
