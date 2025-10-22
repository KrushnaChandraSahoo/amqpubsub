package com.actmq.pubsubsinglePackage;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jms.annotation.EnableJms;
import org.springframework.jms.config.DefaultJmsListenerContainerFactory;

import jakarta.jms.ConnectionFactory;

@Configuration
@EnableJms
public class PubSubListenerFactoryConfiguration {
	@Bean
	public DefaultJmsListenerContainerFactory topicListenerFactory(ConnectionFactory connectionFactory) {
		DefaultJmsListenerContainerFactory factory = new DefaultJmsListenerContainerFactory();
		factory.setConnectionFactory(connectionFactory);
        factory.setPubSubDomain(true); // Important: enables topic (Pub/Sub)
		return factory;
	}
}
