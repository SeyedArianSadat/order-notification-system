package com.arian.notificationservice.service.impl;

import com.arian.notificationservice.event.OrderCreatedEvent;
import com.arian.notificationservice.event.OrderUpdateEvent;
import com.arian.notificationservice.service.EmailService;
import com.arian.notificationservice.service.NotificationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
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
    public void sendOrderUpdatedNotification(OrderUpdateEvent event) {

        String subject = "Order Updated";

        String body = """
            Your order has been updated.

            Order ID : %d
            Customer : %s
            Product  : %s
            Quantity : %d
            Price    : %.2f
            """
                .formatted(
                        event.getOrderId(),
                        event.getCustomerName(),
                        event.getProductName(),
                        event.getQuantity(),
                        event.getPrice()
                );

        emailService.sendEmail(
                "arian@test.com",
                subject,
                body
        );

        log.info("Order update notification sent for order {}", event.getOrderId());
    }
}