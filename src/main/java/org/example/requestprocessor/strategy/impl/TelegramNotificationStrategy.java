package org.example.requestprocessor.strategy.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.requestprocessor.model.entity.OutboxMessage;
import org.example.requestprocessor.model.enums.NotificationType;
import org.example.requestprocessor.model.request.NotificationRequest;
import org.example.requestprocessor.strategy.NotificationStrategy;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.UUID;

@Slf4j
@Component
@RequiredArgsConstructor
public class TelegramNotificationStrategy implements NotificationStrategy {

    private final ObjectMapper objectMapper;

    @Override
    public NotificationType getType() {
        return NotificationType.TG_MESSAGE;
    }

    @Override
    public OutboxMessage prepare(NotificationRequest request) {
        UUID key = UUID.randomUUID();

        String payload;
        try {
            payload = objectMapper.writeValueAsString(request);
        } catch (Exception e) {
            throw new RuntimeException("Ошибка сериализации", e);
        }

        OutboxMessage msg = OutboxMessage.builder()
                .id(UUID.randomUUID())
                .createdAt(LocalDateTime.now())
                .topic("telegram-events")
                .key(key.toString())
                .value(payload)
                .sent(false)
                .attempt(1)
                .build();

        log.info("Подготовлено сообщение для отправки. Key={}, Payload={}, topic={}",
                key, payload, "telegram-events");

        return msg;
    }
}