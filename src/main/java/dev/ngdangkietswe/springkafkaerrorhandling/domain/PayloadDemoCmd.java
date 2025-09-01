package dev.ngdangkietswe.springkafkaerrorhandling.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.UUID;

/**
 * @author ngdangkietswe
 * @since 9/1/2025
 */

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PayloadDemoCmd implements Serializable {
    private String id = UUID.randomUUID().toString();
    private String message;
    private Timestamp createdAt = new Timestamp(System.currentTimeMillis());
}
