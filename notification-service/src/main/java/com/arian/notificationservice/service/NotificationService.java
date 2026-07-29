package com.arian.notificationservice.service;

import com.arian.notificationservice.event.OrderCreatedEvent;
import com.arian.notificationservice.event.OrderUpdateEvent;

public interface NotificationService {

    void sendNotification(OrderCreatedEvent event);

    void sendOrderUpdatedNotification(OrderUpdateEvent event);

}