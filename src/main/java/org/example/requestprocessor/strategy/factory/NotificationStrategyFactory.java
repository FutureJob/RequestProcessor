package org.example.requestprocessor.strategy.factory;

import org.example.requestprocessor.model.enums.NotificationType;
import org.example.requestprocessor.strategy.NotificationStrategy;
import org.springframework.stereotype.Component;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

@Component
public class NotificationStrategyFactory {

    private final Map<NotificationType, NotificationStrategy> strategies =
            new EnumMap<>(NotificationType.class);

    public NotificationStrategyFactory(List<NotificationStrategy> strategyList) {
        strategyList.forEach(s -> strategies.put(s.getType(), s));
    }

    public NotificationStrategy get(NotificationType type) {
        NotificationStrategy strategy = strategies.get(type);
        if (strategy == null) {
            throw new IllegalArgumentException("Нет типа стратегии: " + type);
        }
        return strategy;
    }
}