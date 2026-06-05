package com.example.payment_service.service;

import org.springframework.stereotype.Service;

import com.example.payment_service.dto.PaymentRequest;

/**
 * Service class responsible for handling payment processing.
 */
@Service
public class PaymentService {
	
	 public String processPayment(PaymentRequest request) {

		// Simulate payment processing logic
	        if (request.getAmount() > 0) {
	            return "SUCCESS";
	        }

	        return "FAILED";
	    }

}
