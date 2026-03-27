package com.fooddelivery.service;

import com.fooddelivery.event.*;
import java.util.*;

public class OrderServiceChoreography implements EventListener {
    private Map<Long, String> orders = new HashMap<>();

    public OrderServiceChoreography() {
        EventBus.getInstance().subscribe(this);
    }

    public void createOrder(Long orderId, String restaurant, Double amount) {
        orders.put(orderId, "PENDING");
        System.out.println("OK Order: " + orderId + " created for " + restaurant);
        EventBus.getInstance().publish(new OrderCreatedEvent(orderId, restaurant, amount));
    }

    @Override
    public void onEvent(OrderEvent event) {
        if (event instanceof PaymentProcessedEvent) {
            PaymentProcessedEvent ppe = (PaymentProcessedEvent) event;
            if ("COMPLETED".equals(ppe.getStatus())) {
                orders.put(event.getOrderId(), "PAID");
                System.out.println("OK Order: Payment confirmed for " + event.getOrderId());
            }
        } else if (event instanceof DeliveryAssignedEvent) {
            orders.put(event.getOrderId(), "DELIVERING");
            System.out.println("OK Order: Delivery assigned for " + event.getOrderId());
        }
    }

    public String getOrderStatus(Long orderId) {
        return orders.getOrDefault(orderId, "NOT_FOUND");
    }
}
