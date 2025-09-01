package dev.ngdangkietswe.springkafkaerrorhandling.kafka;

import org.apache.kafka.clients.producer.ProducerConfig;
import org.springframework.boot.autoconfigure.kafka.KafkaProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.core.DefaultKafkaProducerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.core.ProducerFactory;

import java.util.HashMap;
import java.util.Map;

/**
 * @author ngdangkietswe
 * @since 9/1/2025
 */

@Configuration
public class KafkaProducerCfg {

    @Bean
    public ProducerFactory<String, Object> producerFactory(KafkaProperties kafkaProps) {
        Map<String, Object> props = new HashMap<>(kafkaProps.buildProducerProperties());
        return new DefaultKafkaProducerFactory<>(props);
    }

    @Bean
    public KafkaTemplate<String, Object> kafkaTemplate(KafkaProperties kafkaProps) {
        return new KafkaTemplate<>(producerFactory(kafkaProps));
    }
}
