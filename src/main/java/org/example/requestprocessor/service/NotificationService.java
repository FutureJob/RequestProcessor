package org.example.requestprocessor.service;

import lombok.RequiredArgsConstructor;
import org.example.requestprocessor.model.request.NotificationRequest;
import org.example.requestprocessor.repository.OutboxRepository;
import org.example.requestprocessor.strategy.factory.NotificationStrategyFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationStrategyFactory strategyFactory;
    private final OutboxRepository outboxRepository;

    @Transactional
    public void process(NotificationRequest request) {
        var strategy = strategyFactory.get(request.type());

        if (strategy == null) {
            throw new IllegalArgumentException("No strategy for type: " + request.type());
        }

        var msg = strategy.prepare(request);
        outboxRepository.save(msg);
    }
}