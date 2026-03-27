package com.fooddelivery.event;

public class DeliveryAssignedEvent extends OrderEvent {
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
