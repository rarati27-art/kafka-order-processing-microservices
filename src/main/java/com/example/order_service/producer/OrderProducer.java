package com.example.order_service.producer;

import com.example.order_service.model.OrderEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderProducer {

    private final KafkaTemplate<String, OrderEvent> kafkaTemplate;

    public OrderProducer(KafkaTemplate<String, OrderEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendOrder(OrderEvent orderEvent) {

        kafkaTemplate.send("order-events", orderEvent);

        System.out.println("Order event sent: " + orderEvent.getOrderId());
    }
}