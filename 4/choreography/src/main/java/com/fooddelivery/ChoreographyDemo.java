package com.fooddelivery;

import com.fooddelivery.event.*;
import com.fooddelivery.service.*;

public class ChoreographyDemo {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("🎭 EVENT CHOREOGRAPHY - Food Delivery System Demo");
        System.out.println("=".repeat(80));
        System.out.println("Services work INDEPENDENTLY - Each listens to events and reacts");
        System.out.println("No central orchestrator - Decoupled communication\n");

        // Initialize services
        OrderServiceChoreography orderService = new OrderServiceChoreography();
        PaymentServiceChoreography paymentService = new PaymentServiceChoreography();
        DeliveryServiceChoreography deliveryService = new DeliveryServiceChoreography();
        NotificationServiceChoreography notificationService = new NotificationServiceChoreography();

        System.out.println("✅ Services initialized and subscribed to EventBus\n");

        // Step 1: Create order
        System.out.println("Step 1: Customer places order");
        System.out.println("-".repeat(80));
        orderService.createOrder(1001L, "Pho King Good", 25.99);

        // Simulate async processing
        Thread.sleep(2000);

        // Display final status
        System.out.println("\n" + "=".repeat(80));
        System.out.println("📊 FINAL STATUS - Order #1001");
        System.out.println("=".repeat(80));
        System.out.println("Order Status: " + orderService.getOrderStatus(1001L));
        System.out.println("Payment Status: " + paymentService.getPaymentStatus(1001L));
        System.out.println("Delivery Status: " + deliveryService.getDeliveryStatus(1001L));
        System.out.println("=".repeat(80) + "\n");

        System.out.println("📌 KEY POINTS - EVENT CHOREOGRAPHY:");
        System.out.println("  ✅ Loose coupling - Services don't know about each other");
        System.out.println("  ✅ Easy to add new services - Just subscribe to events");
        System.out.println("  ❌ Hard to trace workflow - Logic scattered across services");
        System.out.println("  ❌ Difficult to handle failures - No centralized control\n");
    }
}
