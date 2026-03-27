package com.fooddelivery.service;

import com.fooddelivery.event.*;
import java.util.*;

// Event Bus (Simple implementation)
public class EventBus {
    private static EventBus instance;
    private List<EventListener> listeners = new ArrayList<>();

    private EventBus() {}

    public static synchronized EventBus getInstance() {
        if (instance == null) {
            instance = new EventBus();
        }
        return instance;
    }

    public void subscribe(EventListener listener) {
        listeners.add(listener);
    }

    public void publish(OrderEvent event) {
        System.out.println("\n📢 EVENT PUBLISHED: " + event.getClass().getSimpleName() + 
                         " (Order ID: " + event.getOrderId() + ")");
        listeners.forEach(listener -> listener.onEvent(event));
    }
}

// Listener interface
public interface EventListener {
    void onEvent(OrderEvent event);
}

// Order Service - Listen lần dùng được tạo, kiểm tra inventory
public class OrderServiceChoreography implements EventListener {
    private Map<Long, String> orders = new HashMap<>();

    public OrderServiceChoreography() {
        EventBus.getInstance().subscribe(this);
    }

    public void createOrder(Long orderId, String restaurant, Double amount) {
        orders.put(orderId, "PENDING");
        System.out.println("✅ Order Service: Order " + orderId + " created for " + restaurant);
        EventBus.getInstance().publish(new OrderCreatedEvent(orderId, restaurant, amount));
    }

    @Override
    public void onEvent(OrderEvent event) {
        if (event instanceof PaymentProcessedEvent) {
            PaymentProcessedEvent ppe = (PaymentProcessedEvent) event;
            if ("COMPLETED".equals(ppe.getStatus())) {
                orders.put(event.getOrderId(), "PAID");
                System.out.println("✅ Order Service: Payment confirmed for Order " + event.getOrderId());
            }
        } else if (event instanceof DeliveryAssignedEvent) {
            orders.put(event.getOrderId(), "DELIVERING");
            System.out.println("✅ Order Service: Delivery assigned for Order " + event.getOrderId());
        } else if (event instanceof OrderCompletedEvent) {
            orders.put(event.getOrderId(), "COMPLETED");
            System.out.println("✅ Order Service: Order " + event.getOrderId() + " completed");
        }
    }

    public String getOrderStatus(Long orderId) {
        return orders.getOrDefault(orderId, "NOT_FOUND");
    }
}

// Payment Service - Listen để thanh toán
public class PaymentServiceChoreography implements EventListener {
    private Map<Long, String> payments = new HashMap<>();

    public PaymentServiceChoreography() {
        EventBus.getInstance().subscribe(this);
    }

    @Override
    public void onEvent(OrderEvent event) {
        if (event instanceof OrderCreatedEvent) {
            OrderCreatedEvent oce = (OrderCreatedEvent) event;
            // Simulate payment processing
            boolean paymentSuccess = Math.random() > 0.1; // 90% success rate
            String status = paymentSuccess ? "COMPLETED" : "FAILED";
            payments.put(event.getOrderId(), status);
            
            System.out.println("💳 Payment Service: Processing payment for Order " + event.getOrderId());
            System.out.println("   Amount: $" + oce.getAmount() + " | Status: " + status);
            
            if (paymentSuccess) {
                EventBus.getInstance().publish(
                    new PaymentProcessedEvent(event.getOrderId(), "CREDIT_CARD", status)
                );
            }
        }
    }

    public String getPaymentStatus(Long orderId) {
        return payments.getOrDefault(orderId, "NOT_FOUND");
    }
}

// Delivery Service - Listen để giao hàng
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
                
                System.out.println("🚗 Delivery Service: Assigning driver for Order " + event.getOrderId());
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

// Notification Service - Listen để notify
public class NotificationServiceChoreography implements EventListener {
    public NotificationServiceChoreography() {
        EventBus.getInstance().subscribe(this);
    }

    @Override
    public void onEvent(OrderEvent event) {
        if (event instanceof OrderCreatedEvent) {
            System.out.println("📧 Notification: Order created - ID: " + event.getOrderId());
        } else if (event instanceof PaymentProcessedEvent) {
            System.out.println("📧 Notification: Payment processed - ID: " + event.getOrderId());
        } else if (event instanceof DeliveryAssignedEvent) {
            DeliveryAssignedEvent dae = (DeliveryAssignedEvent) event;
            System.out.println("📧 Notification: Driver " + dae.getDriverName() + 
                             " assigned - Order ID: " + event.getOrderId());
        } else if (event instanceof OrderCompletedEvent) {
            System.out.println("📧 Notification: Order completed - ID: " + event.getOrderId());
        }
    }
}
