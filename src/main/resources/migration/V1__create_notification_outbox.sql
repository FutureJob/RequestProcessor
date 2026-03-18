CREATE TABLE notification_outbox (
                                     id UUID PRIMARY KEY,
                                     created_at TIMESTAMP NOT NULL DEFAULT NOW(),
                                     topic VARCHAR(255) NOT NULL,
                                     key VARCHAR(255) NOT NULL,
                                     value TEXT NOT NULL,
                                     sent BOOLEAN NOT NULL DEFAULT FALSE,
                                     attempt INTEGER NOT NULL DEFAULT 1
);

-- Индекс для быстрого выбора неотправленных сообщений
CREATE INDEX idx_notification_outbox_sent_created_at
    ON notification_outbox (sent, created_at);
