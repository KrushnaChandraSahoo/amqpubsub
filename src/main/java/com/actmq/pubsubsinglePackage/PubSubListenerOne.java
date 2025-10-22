package com.actmq.pubsubsinglePackage;

import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

@Component
public class PubSubListenerOne {

	@JmsListener(destination="pubsubtopic",containerFactory="topicListenerFactory")
	public void recieveMessage(String message) {
		 System.out.println("📩 Listener1 received: " + message);
	}
}
