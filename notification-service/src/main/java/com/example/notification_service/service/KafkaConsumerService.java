package com.example.notification_service.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.example.notification_service.dto.OrderEvent;

/**
 * Kafka consumer service responsible for processing order events.
 */
@Service
public class KafkaConsumerService {
	 private static final Logger logger =
	            LoggerFactory.getLogger(KafkaConsumerService.class);
	
	 /**
     * Consumes order events from Kafka topic
     * and simulates notification processing.
     *
     * @param event order event payload
     */
	  @KafkaListener(topics = "order-topic", groupId = "notification-group-v2")
	  public void consume(OrderEvent event) {
		  logger.info("Received order event: {}", event);
		  logger.info(
	                "Sending notification for orderId: {}",
	                event.getOrderId()
	        );
	 
	  }
	 	
	

}
