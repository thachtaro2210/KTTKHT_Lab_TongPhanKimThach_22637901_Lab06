package com.fooddelivery.service;

import com.fooddelivery.event.*;

public interface EventListener {
    void onEvent(OrderEvent event);
}
