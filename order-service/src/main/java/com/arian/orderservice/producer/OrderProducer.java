package com.arian.orderservice.producer;


import com.arian.orderservice.event.OrderCreatedEvent;
import com.arian.orderservice.event.OrderUpdatedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class OrderProducer {

    private static final String TOPIC = "orders";

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void sendOrderCreatedEvent(OrderCreatedEvent event) {

        kafkaTemplate.send(TOPIC, event)
                .whenComplete((result, ex) -> {

                    if (ex != null) {
                        log.error("Kafka send failed", ex);
                    } else {
                        log.info("Message sent successfully.");
                        log.info("Topic: {}", result.getRecordMetadata().topic());
                        log.info("Partition: {}", result.getRecordMetadata().partition());
                        log.info("Offset: {}", result.getRecordMetadata().offset());
                    }

                });
    }
    public void sendOrderUpdatedEvent(OrderUpdatedEvent event) {

        kafkaTemplate.send("orders-updated", event)
                .whenComplete((result, ex) -> {

                    if (ex != null) {
                        log.error("Failed to send update event", ex);
                    } else {
                        log.info("Order updated event sent successfully.");
                        log.info("Topic: {}", result.getRecordMetadata().topic());
                        log.info("Partition: {}", result.getRecordMetadata().partition());
                        log.info("Offset: {}", result.getRecordMetadata().offset());
                    }

                });
    }
}