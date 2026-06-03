package com.patryck.inventory.messaging;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    public static final String STOCK_ALERT_QUEUE = "stock.alert.queue";
    public static final String STOCK_ALERT_EXCHANGE = "stock.alert.exchange";
    public static final String STOCK_ALERT_ROUTING_KEY = "stock.alert";

    @Bean
    public Queue stockAlertQueue() {
        return QueueBuilder.durable(STOCK_ALERT_QUEUE).build();
    }

    @Bean
    public DirectExchange stockAlertExchange() {
        return new DirectExchange(STOCK_ALERT_EXCHANGE);
    }

    @Bean
    public Binding stockAlertBinding(Queue stockAlertQueue, DirectExchange stockAlertExchange) {
        return BindingBuilder.bind(stockAlertQueue).to(stockAlertExchange).with(STOCK_ALERT_ROUTING_KEY);
    }

    @Bean
    public Jackson2JsonMessageConverter messageConverter() {
        return new Jackson2JsonMessageConverter();
    }

    @Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory factory) {
        RabbitTemplate template = new RabbitTemplate(factory);
        template.setMessageConverter(messageConverter());
        return template;
    }
}
