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

// Events definition
class OrderCreatedEvent extends OrderEvent {
    private String restaurant;
    private Double amount;

    public OrderCreatedEvent(Long orderId, String restaurant, Double amount) {
        super(orderId);
        this.restaurant = restaurant;
        this.amount = amount;
    }

    public String getRestaurant() { return restaurant; }
    public Double getAmount() { return amount; }
}

class PaymentProcessedEvent extends OrderEvent {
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

class DeliveryAssignedEvent extends OrderEvent {
    private String driverName;
    private String vehicleType;

    public DeliveryAssignedEvent(Long orderId, String driverName, String vehicleType) {
        super(orderId);
        this.driverName = driverName;
        this.vehicleType = vehicleType;
    }

    public String getDriverName() { return driverName; }
    public String getVehicleType() { return vehicleType; }
}

class OrderCompletedEvent extends OrderEvent {
    private String status;

    public OrderCompletedEvent(Long orderId, String status) {
        super(orderId);
        this.status = status;
    }

    public String getStatus() { return status; }
}
