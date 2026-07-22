package com.arian.notificationservice.consumer;

import com.arian.notificationservice.event.OrderCreatedEvent;
import com.arian.notificationservice.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class OrderConsumer {

    private final NotificationService notificationService;

    @KafkaListener(topics = "orders",
    groupId = "notification-group")
    public void consume(OrderCreatedEvent event) {

        notificationService.sendNotification(event);

    }

}