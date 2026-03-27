package com.fooddelivery.event;

// Event base class
public abstract class OrderEvent {
    private Long orderId;
    private String timestamp;

    public OrderEvent(Long orderId) {
        this.orderId = orderId;
        this.timestamp = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss")
            .format(new java.util.Date());
    }

    public Long getOrderId() { return orderId; }
    public String getTimestamp() { return timestamp; }
}
