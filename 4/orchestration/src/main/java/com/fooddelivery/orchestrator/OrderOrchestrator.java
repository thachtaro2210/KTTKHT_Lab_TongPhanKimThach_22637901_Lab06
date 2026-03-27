package com.fooddelivery.orchestrator;

import java.util.*;

public class OrderOrchestrator {
    private PaymentOrchestrationService paymentService;
    private DeliveryOrchestrationService deliveryService;
    private Map<Long, WorkflowState> workflowStates = new HashMap<>();

    public enum WorkflowState {
        ORDER_CREATED, PAYMENT_PROCESSING, PAYMENT_COMPLETED, 
        DELIVERY_ASSIGNING, DELIVERY_ASSIGNED, COMPLETED, FAILED
    }

    public OrderOrchestrator(PaymentOrchestrationService paymentService, 
                             DeliveryOrchestrationService deliveryService) {
        this.paymentService = paymentService;
        this.deliveryService = deliveryService;
    }

    public void processOrderWorkflow(Long orderId, String restaurant, Double amount, String address) {
        System.out.println("\n" + "🎯 ORCHESTRATOR STARTING WORKFLOW".replaceAll(".", "="));
        System.out.println("🎯 ORCHESTRATOR STARTING WORKFLOW for Order #" + orderId);
        System.out.println("Restaurant: " + restaurant + " | Amount: $" + amount);
        System.out.println("=".repeat(45) + "\n");

        workflowStates.put(orderId, WorkflowState.ORDER_CREATED);
        System.out.println("📍 Step 1/3: Order Created (Status: ORDER_CREATED)");
        System.out.println("   Restaurant: " + restaurant + "\n");

        // Step 2: Process Payment
        workflowStates.put(orderId, WorkflowState.PAYMENT_PROCESSING);
        System.out.println("📍 Step 2/3: Processing Payment (Orchestrator DIRECTS Payment Service)");
        System.out.println("   Calling PaymentService.processPayment()");

        boolean paymentSuccess = paymentService.processPayment(orderId, amount);
        
        if (paymentSuccess) {
            workflowStates.put(orderId, WorkflowState.PAYMENT_COMPLETED);
            System.out.println("   ✅ Payment COMPLETED\n");

            // Step 3: Assign Delivery
            workflowStates.put(orderId, WorkflowState.DELIVERY_ASSIGNING);
            System.out.println("📍 Step 3/3: Assigning Delivery (Orchestrator DIRECTS Delivery Service)");
            System.out.println("   Calling DeliveryService.assignDelivery()");

            String driver = deliveryService.assignDelivery(orderId, address);
            workflowStates.put(orderId, WorkflowState.DELIVERY_ASSIGNED);
            System.out.println("   ✅ Delivery ASSIGNED to: " + driver + "\n");

            workflowStates.put(orderId, WorkflowState.COMPLETED);
            System.out.println("🏁 WORKFLOW COMPLETED SUCCESSFULLY\n");

        } else {
            workflowStates.put(orderId, WorkflowState.FAILED);
            System.out.println("   ❌ Payment FAILED\n");
            System.out.println("🚫 WORKFLOW FAILED - Orchestrator stops here (no rollback triggered)\n");
        }
    }

    public WorkflowState getWorkflowStatus(Long orderId) {
        return workflowStates.getOrDefault(orderId, WorkflowState.FAILED);
    }

    public String getDetailedStatus(Long orderId) {
        StringBuilder sb = new StringBuilder();
        WorkflowState state = workflowStates.get(orderId);
        
        sb.append("Order #").append(orderId).append(" Workflow Status:\n");
        sb.append("  Step 1: ").append(state == null || state.ordinal() < WorkflowState.PAYMENT_PROCESSING.ordinal() 
            ? "⏳ Pending" : "✅ Order Created").append("\n");
        sb.append("  Step 2: ").append(state == null || state.ordinal() < WorkflowState.PAYMENT_COMPLETED.ordinal() 
            ? "⏳ Pending" : state.equals(WorkflowState.FAILED) ? "❌ Failed" : "✅ Payment Completed").append("\n");
        sb.append("  Step 3: ").append(state == null || state.ordinal() < WorkflowState.DELIVERY_ASSIGNED.ordinal() 
            ? "⏳ Pending" : "✅ Delivery Assigned").append("\n");
        sb.append("  Final: ").append(state == WorkflowState.COMPLETED ? "✅ COMPLETED" 
            : state == WorkflowState.FAILED ? "❌ FAILED" : "⏳ IN PROGRESS").append("\n");
        
        return sb.toString();
    }
}

// Orchestration-specific Services (called by Orchestrator)
public class PaymentOrchestrationService {
    public boolean processPayment(Long orderId, Double amount) {
        // Simulate payment - 90% success rate
        boolean success = Math.random() > 0.1;
        System.out.println("   💳 Processing payment for Order #" + orderId);
        System.out.println("   Amount: $" + amount);
        System.out.println("   Result: " + (success ? "APPROVED" : "DECLINED"));
        return success;
    }
}

public class DeliveryOrchestrationService {
    public String assignDelivery(Long orderId, String address) {
        String[] drivers = {"Driver-Alpha", "Driver-Beta", "Driver-Gamma"};
        String driver = drivers[(int)(Math.random() * drivers.length)];
        System.out.println("   🚗 Assigning driver for Order #" + orderId);
        System.out.println("   Address: " + address);
        System.out.println("   Assigned: " + driver);
        return driver;
    }
}
