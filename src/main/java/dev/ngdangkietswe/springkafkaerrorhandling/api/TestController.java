package dev.ngdangkietswe.springkafkaerrorhandling.api;

import dev.ngdangkietswe.springkafkaerrorhandling.domain.PayloadDemoCmd;
import dev.ngdangkietswe.springkafkaerrorhandling.kafka.KafkaProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * @author ngdangkietswe
 * @since 9/1/2025
 */

@RestController
@RequestMapping("/api/v1/test")
@RequiredArgsConstructor
public class TestController {

    private final KafkaProducer kafkaProducer;

    @PostMapping("/send-message")
    public ResponseEntity<?> sendMessage(@RequestBody PayloadDemoCmd payload) {
        kafkaProducer.sendTestErrorHandlingTopic(payload);
        return ResponseEntity.ok(
                Map.ofEntries(
                        Map.entry("message", payload.getMessage()),
                        Map.entry("status", "success")
                )
        );
    }
}
