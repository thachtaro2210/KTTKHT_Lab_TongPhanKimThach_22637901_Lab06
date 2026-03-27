package com.fooddelivery.event;

public class OrderCreatedEvent extends OrderEvent {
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
