package com.actmq.pubsubsinglePackage;

import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

@Component
public class PubSubListenerThree {
	@JmsListener(destination="pubsubtopic",containerFactory="topicListenerFactory")
	public void recieveMessage(String message) {
		System.out.println("📩 Listener3 received: " + message);
	}
}
