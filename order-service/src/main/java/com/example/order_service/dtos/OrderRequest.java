package com.example.order_service.dtos;

import lombok.Data;

@Data
public class OrderRequest {

	private Long userId;
    private Long productId;
    private int quantity;
}


