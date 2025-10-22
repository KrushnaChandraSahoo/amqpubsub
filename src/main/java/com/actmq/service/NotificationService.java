package com.actmq.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Service;

import com.actmq.entity.Notification;

import jakarta.jms.Topic;

@Service
public class NotificationService {

//    @Autowired
//    private JmsTemplate jmsTemplate;
//
//    @Autowired
//    private Topic notificationTopic;
//
//    public void sendNotification(Notification notification) {
//        jmsTemplate.convertAndSend(notificationTopic, notification);
//    }
}
