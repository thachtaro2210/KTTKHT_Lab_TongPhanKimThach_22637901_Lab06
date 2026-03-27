package com.fooddelivery.service;

import com.fooddelivery.event.*;
import java.util.*;

public class PaymentServiceChoreography implements EventListener {
    private Map<Long, String> payments = new HashMap<>();

    public PaymentServiceChoreography() {
        EventBus.getInstance().subscribe(this);
    }

    @Override
    public void onEvent(OrderEvent event) {
        if (event instanceof OrderCreatedEvent) {
            OrderCreatedEvent oce = (OrderCreatedEvent) event;
            boolean paymentSuccess = Math.random() > 0.1;
            String status = paymentSuccess ? "COMPLETED" : "FAILED";
            payments.put(event.getOrderId(), status);
            
            System.out.println("PAYMENT: Processing for Order " + event.getOrderId());
            System.out.println("   Amount: $" + oce.getAmount() + " | Status: " + status);
            
            if (paymentSuccess) {
                EventBus.getInstance().publish(
                    new PaymentProcessedEvent(event.getOrderId(), "CREDIT_CARD", status)
                );
            }
        }
    }

    public String getPaymentStatus(Long orderId) {
        return payments.getOrDefault(orderId, "NOT_FOUND");
    }
}
