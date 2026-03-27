package com.fooddelivery.orchestrator;

public class PaymentOrchestrationService {
    public boolean processPayment(Long orderId, Double amount) {
        boolean success = Math.random() > 0.1;
        System.out.println("   PAYMENT: Processing for Order #" + orderId);
        System.out.println("   Amount: $" + amount);
        System.out.println("   Result: " + (success ? "APPROVED" : "DECLINED"));
        return success;
    }
}
