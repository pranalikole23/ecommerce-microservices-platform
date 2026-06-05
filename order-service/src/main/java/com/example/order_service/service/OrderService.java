package com.example.order_service.service;


import org.springframework.stereotype.Service;

import com.example.order_service.clients.PaymentClient;
import com.example.order_service.clients.ProductClient;
import com.example.order_service.dtos.OrderEvent;
import com.example.order_service.dtos.OrderRequest;
import com.example.order_service.dtos.OrderResponse;
import com.example.order_service.dtos.PaymentRequest;
import com.example.order_service.entity.Order;
import com.example.order_service.repository.OrderRepository;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;

/**
 * Service class responsible for handling order processing workflow.
 */
@Service
@RequiredArgsConstructor 
public class OrderService {
	
	private final OrderRepository orderRepository;
    private final ProductClient productClient;
    private final PaymentClient paymentClient;
    private final KafkaProducerService kafkaProducerService;
    
    
    
    /**
     * Places a new order after validating stock
     * and processing payment.
     *
     * @param request order request payload
     * @return order response
     */
    
    @CircuitBreaker(name = "paymentService",fallbackMethod = "paymentFallback")
    public OrderResponse placeOrder(OrderRequest request) {

    	// Validate product stock availability
        Integer stock = productClient.getStock(request.getProductId());

        if (stock < request.getQuantity()) {
            throw new RuntimeException("Insufficient stock");
        }

        //  Create order with initial PENDING status
        Order order = new Order();
        order.setUserId(request.getUserId());
        order.setProductId(request.getProductId());
        order.setQuantity(request.getQuantity());
        order.setStatus("PENDING");

        order = orderRepository.save(order);

        // Process payment using payment-service
        
        PaymentRequest paymentRequest = new PaymentRequest();
        paymentRequest.setOrderId(order.getId());
        paymentRequest.setAmount(1000);

        String paymentStatus = paymentClient.processPayment(paymentRequest);


        //Update order status based on payment response
        
        if ("SUCCESS".equals(paymentStatus)) {
            order.setStatus("CONFIRMED");
            
            kafkaProducerService.sendOrderEvent(
                    new OrderEvent(order.getId(), "CONFIRMED", "Order placed successfully"));
            
        } else {
            order.setStatus("CANCELLED");
        }

        orderRepository.save(order);

        return new OrderResponse(order.getId(), order.getStatus());
    }
    
    
    
    /**
     * Fallback method triggered when payment service is unavailable.
     */
    public OrderResponse paymentFallback(OrderRequest request, Exception ex) {

    	
    	return new OrderResponse(request.getUserId(),"FAILED - Payment service is currently unavailable.");
    	    
         
    }

}
