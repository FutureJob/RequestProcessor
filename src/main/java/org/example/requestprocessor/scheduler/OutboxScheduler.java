package org.example.requestprocessor.scheduler;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.requestprocessor.repository.OutboxRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class OutboxScheduler {

    private final OutboxRepository outboxRepository;
    private final KafkaTemplate<String, String> kafkaTemplate;

    @Value("${outbox.batch-size}")
    private int batchSize;

    @Scheduled(fixedDelayString = "${outbox.delay-ms}")
    public void sendMessages() {
        var batch = outboxRepository.findBatch(batchSize);

        for (var msg : batch) {
            try {
                kafkaTemplate.send(msg.getTopic(), msg.getKey(), msg.getValue()).get();
                msg.setSent(true);
            } catch (Exception e) {
                msg.setAttempt(msg.getAttempt() + 1);
                log.error("Ошибка отправки сообщения {}: {}", msg.getId(), e.getMessage());
            }
        }

        outboxRepository.saveAll(batch);
    }
}
