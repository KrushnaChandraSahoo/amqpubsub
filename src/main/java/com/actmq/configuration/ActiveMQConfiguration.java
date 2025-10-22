package com.actmq.configuration;

import org.apache.activemq.command.ActiveMQTopic;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import jakarta.jms.Topic;
@Configuration
public class ActiveMQConfiguration {
//	@Value("${app.queue.order}")
//	private String orderQueueName;

	@Value("${app.topic.orderEvents}")
	private String topicName;

//	@Bean
//	public Queue orderQueue() {
//		return new ActiveMQQueue(orderQueueName);
//	}

	@Bean
	public Topic orderTopic() {
		return new ActiveMQTopic(topicName);
	}
}
