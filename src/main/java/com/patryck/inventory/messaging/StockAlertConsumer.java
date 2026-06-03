package com.patryck.inventory.messaging;

import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class StockAlertConsumer {

    @RabbitListener(queues = RabbitMQConfig.STOCK_ALERT_QUEUE)
    public void processAlert(StockAlertMessage message) {
        log.warn("ALERTA DE ESTOQUE BAIXO RECEBIDO!");
        log.warn("Produto: {} (SKU: {})", message.productName(), message.sku());
        log.warn("Quantidade atual: {} | Mínimo: {}", message.currentQuantity(), message.minimumStock());
        // Aqui você pode integrar: envio de e-mail, SMS, Slack, etc.
    }
}
