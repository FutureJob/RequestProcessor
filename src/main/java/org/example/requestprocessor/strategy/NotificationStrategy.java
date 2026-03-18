package org.example.requestprocessor.strategy;

import org.example.requestprocessor.model.entity.OutboxMessage;
import org.example.requestprocessor.model.enums.NotificationType;
import org.example.requestprocessor.model.request.NotificationRequest;

public interface NotificationStrategy {
    NotificationType getType();
    OutboxMessage prepare(NotificationRequest request);
}