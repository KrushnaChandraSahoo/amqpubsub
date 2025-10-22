package com.actmq.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Service;

import com.actmq.entity.Order;

import jakarta.jms.Topic;

@Service
public class OrderService {
	@Autowired
	private JmsTemplate jmsTemplate;

//    @Autowired
//    private Queue orderQueue;

	@Autowired
	@Qualifier("orderTopic")
	private Topic orderTopic;

	public void placeOrder(Order order) {
		// save to DB (pseudo)
		System.out.println("Order saved: " + order.getOrderId());
		// send to queue
		jmsTemplate.convertAndSend(orderTopic, order);
	}
}
