package com.TranAn.order_service.config;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.core.KafkaTemplate;

@Configuration(proxyBeanMethods = false)
@RequiredArgsConstructor
@Slf4j
public class ManualConfiguration {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    @PostConstruct
    void setup() {
        log.info("Enabling observation for KafkaTemplate...");
        this.kafkaTemplate.setObservationEnabled(true);
        log.info("KafkaTemplate observation enable");
    }
}