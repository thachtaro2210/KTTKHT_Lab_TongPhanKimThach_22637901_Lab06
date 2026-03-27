package com.fooddelivery.service;

import com.fooddelivery.event.*;
import java.util.*;

public class DeliveryServiceChoreography implements EventListener {
    private Map<Long, String> deliveries = new HashMap<>();

    public DeliveryServiceChoreography() {
        EventBus.getInstance().subscribe(this);
    }

    @Override
    public void onEvent(OrderEvent event) {
        if (event instanceof PaymentProcessedEvent) {
            PaymentProcessedEvent ppe = (PaymentProcessedEvent) event;
            if ("COMPLETED".equals(ppe.getStatus())) {
                String[] drivers = {"Driver-A", "Driver-B", "Driver-C"};
                String driver = drivers[(int)(Math.random() * drivers.length)];
                deliveries.put(event.getOrderId(), "ASSIGNED");
                
                System.out.println("DELIVERY: Assigning for Order " + event.getOrderId());
                System.out.println("   Driver: " + driver);
                
                EventBus.getInstance().publish(
                    new DeliveryAssignedEvent(event.getOrderId(), driver, "MOTORCYCLE")
                );
            }
        }
    }

    public String getDeliveryStatus(Long orderId) {
        return deliveries.getOrDefault(orderId, "NOT_FOUND");
    }
}
