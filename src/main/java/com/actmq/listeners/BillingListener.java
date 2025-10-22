package com.actmq.listeners;

import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

import com.actmq.entity.Order;

@Component
public class BillingListener {

    @JmsListener(destination = "orderTopic", containerFactory = "topicListenerFactory")
    public void handleOrder(Order order) {
        System.out.println("💳 Billing processed for order: " + order.getOrderId());
    }
}