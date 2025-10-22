package com.actmq.pubsubsinglePackage;

import org.apache.activemq.command.ActiveMQTopic;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import jakarta.jms.Topic;

@Configuration
public class PubSubConfiguration {
	
	@Value("${app.topic.name}")
	private String topicName;
	
	@Bean
	public Topic myTopic() {
		return new ActiveMQTopic(topicName);
	}

}
