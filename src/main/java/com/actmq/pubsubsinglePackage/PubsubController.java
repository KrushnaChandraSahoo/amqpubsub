package com.actmq.pubsubsinglePackage;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.jms.Topic;

@RestController
@RequestMapping("/activemq/pubsub")
public class PubsubController {

	@Autowired
	private JmsTemplate jmsTemplate;
	
	@Autowired
	@Qualifier("myTopic")  
	private Topic topic;
	
	
	@PostMapping("/sendMessage")
	public String sendPubsub(@RequestParam String message) {
		jmsTemplate.convertAndSend(topic, message);
		return "✅ Pub-Sub message sent successfully: " + message;
	}
	@PostMapping("/sendBodyMessage")
	public String sendPubsubReqBody(@RequestBody String message) {
		jmsTemplate.convertAndSend(topic, message);
		return "✅ Pub-Sub message sent successfully: " + message;
	}
}
