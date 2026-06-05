package com.example.order_service.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.order_service.dtos.OrderRequest;
import com.example.order_service.dtos.OrderResponse;
import com.example.order_service.service.OrderService;

import lombok.RequiredArgsConstructor;

/**
 * REST controller responsible for handling order-related operations.
 *
 * Exposes APIs for creating and managing customer orders.
 */
@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {
	
	private final OrderService orderService;
	
    /**
     * Creates a new order.
     *
     * @param request order request payload
     * @return created order response
     */
	 @PostMapping
	    public ResponseEntity<OrderResponse> placeOrder(@RequestBody OrderRequest request) {
	        return ResponseEntity.ok(orderService.placeOrder(request));
	    }
	 
	
}
