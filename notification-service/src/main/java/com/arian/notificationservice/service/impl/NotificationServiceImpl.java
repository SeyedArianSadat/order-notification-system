package com.arian.notificationservice.service.impl;

import com.arian.notificationservice.event.OrderCreatedEvent;
import com.arian.notificationservice.service.EmailService;
import com.arian.notificationservice.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NotificationServiceImpl implements NotificationService {

    private final EmailService emailService;

    @Override
    public void sendNotification(OrderCreatedEvent event) {

        emailService.sendEmail(
                "arian@test.com",
                "New Order",
                "Customer : " + event.getCustomerName()
                        + "\nProduct : " + event.getProductName()
                        + "\nQuantity : " + event.getQuantity()
                        + "\nPrice : " + event.getPrice()
        );

    }
}