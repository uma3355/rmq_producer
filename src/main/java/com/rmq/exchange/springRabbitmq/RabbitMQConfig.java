package com.rmq.exchange.springRabbitmq;

import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.connection.CachingConnectionFactory;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitAdmin;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.amqp.support.converter.SimpleMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {
    // =================== CONNECTION FACTORY ===================
    @Bean
    public CachingConnectionFactory rabbitMQConnectionFactory() {
        CachingConnectionFactory cf = new CachingConnectionFactory("localhost");
        cf.setPort(5672);
        cf.setUsername("admin"); // <--- replace with your user
        cf.setPassword("guest"); // <--- replace with your password
        cf.setVirtualHost("/");  // default vhost
        return cf;
    }

    // =================== RABBIT TEMPLATE ===================
    @Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory rabbitMQConnectionFactory,
                                         MessageConverter messageConverter) {
        RabbitTemplate template = new RabbitTemplate(rabbitMQConnectionFactory);
        template.setMessageConverter(messageConverter);
        template.setMandatory(true);
        template.setReceiveTimeout(3000);
        template.setReplyTimeout(5000);

        template.setReturnsCallback(returned -> {
            System.err.println("Message returned: " + returned.getMessage());
            System.err.println("Reply code: " + returned.getReplyCode());
            System.err.println("Reply text: " + returned.getReplyText());
        });

        template.setConfirmCallback((correlationData, ack, cause) -> {
            if (ack) System.out.println("Message confirmed: " + correlationData);
            else System.err.println("Message not confirmed: " + cause);
        });

        return template;
    }

    // =================== MESSAGE CONVERTERS ===================
    @Bean
    public MessageConverter messageConverter() {
        return new Jackson2JsonMessageConverter(); // For RabbitTemplate/JSON
    }

    @Bean
    public MessageConverter simpleMessageConverter() {
        return new SimpleMessageConverter(); // For Camel route consuming byte[]
    }

//    // =================== RABBIT ADMIN ===================
    @Bean
    public RabbitAdmin rabbitAdmin(ConnectionFactory rabbitMQConnectionFactory) {
        RabbitAdmin admin = new RabbitAdmin(rabbitMQConnectionFactory);
        admin.setAutoStartup(true);
        return admin;
    }
//
//    // =================== QUEUES ===================
//    @Bean
//    public Queue inputQueue() {
//        return new Queue("spring.rabbit.input.queue", true);
//    }
//
//    @Bean
//    public Queue outputQueue() {
//        return new Queue("spring.rabbit.output.queue", true);
//    }
}
