package com.TranAn.order_service.listener;

import com.TranAn.order_service.event.OrderPlacedEvent;
import io.micrometer.observation.Observation;
import io.micrometer.observation.ObservationRegistry;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class OrderPlacedEventListener { // Sửa tên class (typo)
    private final KafkaTemplate<String, OrderPlacedEvent> kafkaTemplate;
    private final ObservationRegistry observationRegistry;

    @EventListener
    public void handleOrderPlacedEvent(OrderPlacedEvent event) {
        log.info("Order Placed Event Received, Sending order placed to notification topic: {}", event.getOrderNumber());

        Observation.createNotStarted("notification-topic", this.observationRegistry)
                .observe(() -> {
                    kafkaTemplate.send("notificationTopic", event.getOrderNumber(), event)
                            .whenComplete((result, throwable) -> {
                                if (throwable != null) {
                                    log.error("Failed to send message to Kafka for order: {}", event.getOrderNumber(), throwable);
                                } else {
                                    log.info("Message sent successfully to Kafka for order: {}", event.getOrderNumber());
                                }
                            });
                });
    }
}