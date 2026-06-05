package com.example.order_service.clients;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.order_service.dtos.PaymentRequest;

/**
 * Feign client for communicating with payment-service.
 */
@FeignClient(name = "payment-service")
public interface PaymentClient {
	
	/**
     * Processes payment for an order.
     *
     * @param request payment request payload
     * @return payment processing status
     */
	@PostMapping("/payments/process")
    String processPayment(@RequestBody PaymentRequest request);

}
