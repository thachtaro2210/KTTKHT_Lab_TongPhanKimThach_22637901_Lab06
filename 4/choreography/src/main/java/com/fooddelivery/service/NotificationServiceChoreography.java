package com.fooddelivery.service;

import com.fooddelivery.event.*;

public class NotificationServiceChoreography implements EventListener {
    public NotificationServiceChoreography() {
        EventBus.getInstance().subscribe(this);
    }

    @Override
    public void onEvent(OrderEvent event) {
        if (event instanceof OrderCreatedEvent) {
            System.out.println("NOTIFY: Order created - " + event.getOrderId());
        } else if (event instanceof PaymentProcessedEvent) {
            System.out.println("NOTIFY: Payment processed - " + event.getOrderId());
        } else if (event instanceof DeliveryAssignedEvent) {
            DeliveryAssignedEvent dae = (DeliveryAssignedEvent) event;
            System.out.println("NOTIFY: Driver " + dae.getDriverName() + " assigned - " + event.getOrderId());
        }
    }
}
