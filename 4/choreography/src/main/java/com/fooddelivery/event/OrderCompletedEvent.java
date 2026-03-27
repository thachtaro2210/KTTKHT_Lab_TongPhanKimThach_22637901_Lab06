package com.fooddelivery.event;

public class OrderCompletedEvent extends OrderEvent {
    private String status;

    public OrderCompletedEvent(Long orderId, String status) {
        super(orderId);
        this.status = status;
    }

    public String getStatus() { return status; }
}
