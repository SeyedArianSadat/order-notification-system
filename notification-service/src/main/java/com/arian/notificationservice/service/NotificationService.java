package com.arian.notificationservice.service;

import com.arian.notificationservice.event.OrderCreatedEvent;

public interface NotificationService {

    void sendNotification(OrderCreatedEvent event);

}