package com.example.order_service.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.example.order_service.dtos.OrderEvent;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class KafkaProducerService {
	
	
	private final KafkaTemplate<String, Object> kafkaTemplate;

	private static final String TOPIC = "order-topic";
	
	public void sendOrderEvent(OrderEvent event) {
		System.out.println(event.getMessage());
        kafkaTemplate.send(TOPIC, event);
    }
	
}
