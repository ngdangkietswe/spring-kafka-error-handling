package dev.ngdangkietswe.springkafkaerrorhandling.kafka;

import dev.ngdangkietswe.springkafkaerrorhandling.common.KafkaConstant;
import dev.ngdangkietswe.springkafkaerrorhandling.domain.PayloadDemoCmd;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Component;

import java.util.concurrent.CompletableFuture;

/**
 * @author ngdangkietswe
 * @since 9/1/2025
 */

@Component
@RequiredArgsConstructor
@Slf4j
public class KafkaProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void sendMessage(String topic, Object message) {
        CompletableFuture<SendResult<String, Object>> future = kafkaTemplate.send(topic, message);
        future.whenComplete((result, ex) -> {
            if (ex == null) {
                System.out.println("Sent message=[" + message +
                        "] with offset=[" + result.getRecordMetadata().offset() + "]");
            } else {
                System.out.println("Unable to send message=[" +
                        message + "] due to : " + ex.getMessage());
            }
        });
    }

    public void sendTestErrorHandlingTopic(PayloadDemoCmd payload) {
        log.info("Sending message to topic {}: {}", KafkaConstant.TOPIC_DEMO_ERR_HANDLING, payload);
        sendMessage(KafkaConstant.TOPIC_DEMO_ERR_HANDLING, payload);
    }
}
