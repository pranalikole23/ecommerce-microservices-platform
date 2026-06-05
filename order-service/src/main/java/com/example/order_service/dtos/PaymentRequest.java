package com.example.order_service.dtos;

import lombok.Data;

@Data
public class PaymentRequest {

	private Long orderId;
    private double amount;
}
