package com.rmq.exchange.deploymentid;

import org.springframework.amqp.core.AmqpAdmin;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Service;

@Service
public class RmqProducer {
    @Autowired
    private JmsTemplate jmsTemplate;

    @Autowired
    private AmqpAdmin amqpAdmin;

    public void sendMessage(String queueName, String message) {
        //createQueueIfNotExists(queueName);
        jmsTemplate.convertAndSend(queueName, message);
    }

    public void createQueueIfNotExists(String queueName) {
        Queue queue = new Queue(queueName, true);
        amqpAdmin.declareQueue(queue);
    }
//    public void sendToExchange(String exchangeName, String routingKey, String payload) {
//        rabbitTemplate.convertAndSend(exchangeName,routingKey, payload);
//    }

}
