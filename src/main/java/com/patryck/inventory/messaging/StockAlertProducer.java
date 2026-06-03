package com.patryck.inventory.messaging;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class StockAlertProducer {

    private final RabbitTemplate rabbitTemplate;

    public void sendAlert(StockAlertMessage message) {
        log.warn("Enviando alerta de estoque baixo: SKU={}, Quantidade={}",
            message.sku(), message.currentQuantity());
        rabbitTemplate.convertAndSend(
            RabbitMQConfig.STOCK_ALERT_EXCHANGE,
            RabbitMQConfig.STOCK_ALERT_ROUTING_KEY,
            message
        );
    }
}
