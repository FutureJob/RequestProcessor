package org.example.requestprocessor.repository;

import org.example.requestprocessor.model.entity.OutboxMessage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface OutboxRepository extends JpaRepository<OutboxMessage, UUID> {

    @Query(
            value = """
            SELECT * FROM notification_outbox
            WHERE sent = false
            ORDER BY created_at ASC
            LIMIT :limit
        """,
            nativeQuery = true
    )
    List<OutboxMessage> findBatch(@Param("limit") int limit);
}