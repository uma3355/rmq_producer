package com.rmq.exchange.springRabbitmq;


import org.springframework.amqp.core.AmqpAdmin;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class RabbitMqProducer {


    @Autowired
    RabbitTemplate rabbitTemplate;

    @Autowired
    private AmqpAdmin amqpAdmin;

    @GetMapping("/send/rabbitTemplate")
    public String sendRbt(@RequestParam String value) {
//        createQueueIfNotExists("spring.rabbit.input.queue");
        for(int i=0;i<500000;i++){
            rabbitTemplate.convertAndSend("","spring.rabbit.input.queue", value);
        } return "success";
    }

    public void createQueueIfNotExists(String queueName) {
        Queue queue = new Queue(queueName, true);
        amqpAdmin.declareQueue(queue);
    }
}
