package com.fooddelivery.service;

import com.fooddelivery.event.*;
import java.util.*;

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
        System.out.println("\nPUBLISH: " + event.getClass().getSimpleName() + " (Order: " + event.getOrderId() + ")");
        listeners.forEach(listener -> listener.onEvent(event));
    }
}
