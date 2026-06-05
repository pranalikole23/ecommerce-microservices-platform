package com.example.order_service.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * Feign client for communicating with product-service.
 */
@FeignClient(name = "product-service")
public interface ProductClient {
	
	 /**
     * Fetches available stock quantity for a product.
     *
     * @param id product id
     * @return available stock count
     */
	@GetMapping("/products/{id}/stock")
    Integer getStock(@PathVariable Long id);

}
