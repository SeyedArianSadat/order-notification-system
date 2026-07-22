package com.arian.notificationservice.service.impl;

import com.arian.notificationservice.event.OrderCreatedEvent;
import com.arian.notificationservice.service.NotificationService;
import org.springframework.stereotype.Service;

@Service
public class NotificationServiceImpl implements NotificationService {

    @Override
    public void sendNotification(OrderCreatedEvent event) {

        System.out.println("================================");
        System.out.println("NEW ORDER RECEIVED");
        System.out.println(event);
        System.out.println("================================");

    }
}