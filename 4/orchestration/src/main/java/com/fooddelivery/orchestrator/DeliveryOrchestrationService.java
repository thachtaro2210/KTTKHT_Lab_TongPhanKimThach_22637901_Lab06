package com.fooddelivery.orchestrator;

public class DeliveryOrchestrationService {
    public String assignDelivery(Long orderId, String address) {
        String[] drivers = {"Driver-Alpha", "Driver-Beta", "Driver-Gamma"};
        String driver = drivers[(int)(Math.random() * drivers.length)];
        System.out.println("   DELIVERY: Assigning for Order #" + orderId);
        System.out.println("   Address: " + address);
        System.out.println("   Assigned: " + driver);
        return driver;
    }
}
