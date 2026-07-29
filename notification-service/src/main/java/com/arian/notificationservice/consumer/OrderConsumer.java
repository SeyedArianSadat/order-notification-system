package com.arian.notificationservice.consumer;

import com.arian.notificationservice.event.OrderCreatedEvent;
import com.arian.notificationservice.event.OrderUpdateEvent;
import com.arian.notificationservice.service.NotificationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class OrderConsumer {

    private final NotificationService notificationService;

    @KafkaListener(topics = "orders")
    public void consume(OrderCreatedEvent event){

        log.info("Order received : {}", event);

        notificationService.sendNotification(event);

        log.info("Notification sent successfully");

    }
    @KafkaListener(
            topics = "orders-updated",
            groupId = "notification-group"
    )
    public void consumeUpdatedOrder(OrderUpdateEvent event) {

        log.info("Order update event received : {}", event);

        notificationService.sendOrderUpdatedNotification(event);
    }

}