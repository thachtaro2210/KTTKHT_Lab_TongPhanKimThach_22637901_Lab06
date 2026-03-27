package com.fooddelivery;

import com.fooddelivery.orchestrator.*;

public class OrchestrationDemo {
    public static void main(String[] args) {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("🎼 EVENT ORCHESTRATION - Food Delivery System Demo");
        System.out.println("=".repeat(80));
        System.out.println("Orchestrator CONTROLS the workflow - Services respond to commands");
        System.out.println("Centralized coordination - Clear execution sequence\n");

        // Initialize orchestrator with services
        PaymentOrchestrationService paymentService = new PaymentOrchestrationService();
        DeliveryOrchestrationService deliveryService = new DeliveryOrchestrationService();
        OrderOrchestrator orchestrator = new OrderOrchestrator(paymentService, deliveryService);

        System.out.println("✅ Orchestrator initialized with Payment and Delivery Services\n");

        // Process order through orchestrator
        Long orderId = 2002L;
        orchestrator.processOrderWorkflow(
            orderId,
            "Burger Paradise",
            35.50,
            "123 Main St, City Center"
        );

        // Display final status
        System.out.println("=".repeat(80));
        System.out.println("📊 WORKFLOW STATE TRACKING");
        System.out.println("=".repeat(80));
        System.out.println(orchestrator.getDetailedStatus(orderId));
        System.out.println("=".repeat(80) + "\n");

        System.out.println("📌 KEY POINTS - EVENT ORCHESTRATION:");
        System.out.println("  ✅ Clear workflow visibility - All logic in one place");
        System.out.println("  ✅ Centralized control - Easy to manage state transitions");
        System.out.println("  ✅ Simple debugging - Trace exact execution path");
        System.out.println("  ❌ Tight coupling - Services depend on orchestrator");
        System.out.println("  ❌ Single point of failure - If orchestrator fails, workflow fails\n");
    }
}
