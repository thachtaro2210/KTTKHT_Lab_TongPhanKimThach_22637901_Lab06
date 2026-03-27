package com.fooddelivery.event;

public class PaymentProcessedEvent extends OrderEvent {
    private String paymentMethod;
    private String status;

    public PaymentProcessedEvent(Long orderId, String paymentMethod, String status) {
        super(orderId);
        this.paymentMethod = paymentMethod;
        this.status = status;
    }

    public String getPaymentMethod() { return paymentMethod; }
    public String getStatus() { return status; }
}
