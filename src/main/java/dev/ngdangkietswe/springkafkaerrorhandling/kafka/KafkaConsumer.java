package dev.ngdangkietswe.springkafkaerrorhandling.kafka;

import dev.ngdangkietswe.springkafkaerrorhandling.common.KafkaConstant;
import dev.ngdangkietswe.springkafkaerrorhandling.domain.PayloadDemoCmd;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.common.errors.RetriableException;
import org.springframework.kafka.annotation.DltHandler;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.RetryableTopic;
import org.springframework.kafka.retrytopic.DltStrategy;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.retry.annotation.Backoff;
import org.springframework.stereotype.Component;

/**
 * @author ngdangkietswe
 * @since 9/1/2025
 */

@Component
@Slf4j
public class KafkaConsumer {

    @RetryableTopic(
            attempts = "4", // Initial attempt + 3 retries
            backoff = @Backoff(delay = 1000, multiplier = 2), // Exponential backoff: 1s, 2s, 4s
            dltStrategy = DltStrategy.FAIL_ON_ERROR, // No retry to DLT topic
            include = {RetriableException.class, RuntimeException.class} // Retry on these exceptions
    )
    @KafkaListener(
            topics = KafkaConstant.TOPIC_DEMO_ERR_HANDLING,
            concurrency = KafkaConstant.CONSUMER_CONCURRENCY
    )
    public void listenTopicDemoCommand(@Payload PayloadDemoCmd payload) {
        log.info("Received Payload Demo Command: {}", payload);
        // Add your processing logic here ...
        // Test error handling by throwing an exception
        throw new RuntimeException("Simulated processing error");
    }

    @DltHandler
    public void dltHandler(PayloadDemoCmd payload) {
        log.error("Message moved to DLT: {}", payload);
        // Handle the message that has been moved to the DLT
        // e.g., log it, alert, or store for manual review
    }
}
