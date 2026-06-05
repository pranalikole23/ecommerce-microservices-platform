package com.example.payment_service.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.payment_service.dto.PaymentRequest;
import com.example.payment_service.service.PaymentService;

import lombok.RequiredArgsConstructor;

/**
 * REST controller responsible for handling payment operations.
 */
@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
public class PaymentController {

	private final PaymentService paymentService;

	 /**
     * Processes payment request for an order.
     *
     * @param request payment request payload
     * @return payment processing status
     */
    @PostMapping("/process")
    public ResponseEntity<String> process(@RequestBody PaymentRequest request) {
        return ResponseEntity.ok(paymentService.processPayment(request));
    }
}
