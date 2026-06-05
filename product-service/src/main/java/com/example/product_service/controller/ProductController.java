package com.example.product_service.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.product_service.dto.ProductRequest;
import com.example.product_service.entity.Product;
import com.example.product_service.service.ProductService;

import lombok.RequiredArgsConstructor;

/**
 * REST controller responsible for handling product-related operations.
 */
@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {
	
	private final ProductService service;

	 /**
     * Creates a new product.
     *
     * @param request product request payload
     * @return created product details
     */
    @PostMapping
    public ResponseEntity<Product> create(@RequestBody ProductRequest request) {
        return ResponseEntity.ok(service.createProduct(request));
    }

    /**
     * Fetches all available products.
     *
     * @return list of products
     */
    @GetMapping
    public ResponseEntity<List<Product>> getAll() {
        return ResponseEntity.ok(service.getAllProducts());
    }

    /**
     * Fetches product details by product id.
     *
     * @param id product id
     * @return product details
     */
    @GetMapping("/{id}")
    public ResponseEntity<Product> get(@PathVariable Long id) {
        return ResponseEntity.ok(service.getProduct(id));
    }
    

    /**
     * Fetches available stock quantity for a product.
     * Used internally by order-service for stock validation.
     *
     * @param id product id
     * @return available stock count
     */
    // Used internally by order-service for stock validation.
    @GetMapping("/{id}/stock")
    public ResponseEntity<Integer> getStock(@PathVariable Long id) {
        return ResponseEntity.ok(service.getStock(id));
    }

}
