package com.actmq.listeners;

import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

import com.actmq.entity.Order;

@Component
public class InventoryListener {

    @JmsListener(destination = "orderTopic")
    public void processOrder(Order order) {
        System.out.println("Inventory updated for Order: " + order.getOrderId());
    }
}