package com.service.notification.infrastructure.config;

import com.service.notification.application.service.NotificationService;
import com.service.notification.domain.ports.NotificationOutputPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Map;

@Configuration
public class BeanConfiguration {

    @Bean
    public NotificationService notificationService(Map<String, NotificationOutputPort> notificationOutputPortMap) {
        return new NotificationService(notificationOutputPortMap);
    }
}