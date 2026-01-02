package com.rmq.exchange.deploymentid;

import com.rabbitmq.jms.admin.RMQConnectionFactory;

import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Exchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitAdmin;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jms.config.DefaultJmsListenerContainerFactory;
import org.springframework.jms.connection.CachingConnectionFactory;
import org.springframework.jms.core.JmsTemplate;

@Configuration
public class RmqConfig {
    @Bean
    public RMQConnectionFactory rabbitMqConnectionFactory() {
        RMQConnectionFactory rmqConnectionFactory = new RMQConnectionFactory();
        rmqConnectionFactory.setHost("localhost");
        rmqConnectionFactory.setPort(5672);
        rmqConnectionFactory.setUsername("admin");
        rmqConnectionFactory.setPassword("guest");
        rmqConnectionFactory.setVirtualHost("/");

        // Required for JMS semantics
//        rmqConnectionFactory.setUseSsl(false);
//        rmqConnectionFactory.setSslAlgorithm("");

        return rmqConnectionFactory;
    }

    @Bean
    public CachingConnectionFactory cachingConnectionFactory(RMQConnectionFactory rmqConnectionFactory) {
        CachingConnectionFactory cachingConnectionFactory =
                new CachingConnectionFactory(rmqConnectionFactory);

        // Pool configuration
        cachingConnectionFactory.setSessionCacheSize(10);
        cachingConnectionFactory.setReconnectOnException(true);

        return cachingConnectionFactory;
    }

//    @Bean(name = "jmsListenerContainerFactory")
//    public DefaultJmsListenerContainerFactory jmsListenerContainerFactory(
//            CachingConnectionFactory cachingConnectionFactory) {
//
//        DefaultJmsListenerContainerFactory factory =
//                new DefaultJmsListenerContainerFactory();
//        factory.setConnectionFactory(cachingConnectionFactory);
//        factory.setConcurrency("2");
//        return factory;
//    }

    @Bean
    public JmsTemplate jmsTemplate(CachingConnectionFactory cachingConnectionFactory) {
        JmsTemplate jmsTemplate = new JmsTemplate(cachingConnectionFactory);
        return jmsTemplate;
    }

}

