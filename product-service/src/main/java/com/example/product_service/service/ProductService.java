package com.example.product_service.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.product_service.dto.ProductRequest;
import com.example.product_service.entity.Product;
import com.example.product_service.repository.ProductRepository;

import lombok.RequiredArgsConstructor;

/**
 * Service class responsible for handling product operations.
 */
@Service
@RequiredArgsConstructor
public class ProductService {
	
	private final ProductRepository repository;


    /**
     * Creates and saves a new product.
     *
     * @param request product request payload
     * @return saved product details
     */
    public Product createProduct(ProductRequest request) {
        Product product = new Product();
        product.setName(request.getName());
        product.setPrice(request.getPrice());
        product.setStock(request.getStock());
        return repository.save(product);
    }
    /**
     * Fetches all available products.
     *
     * @return list of products
     */
    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    /**
     * Fetches product details by product id.
     *
     * @param id product id
     * @return product details
     */
    public Product getProduct(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }
    
    /**
     * Fetches available stock for a product.
     *
     * @param id product id
     * @return available stock quantity
     */
    public int getStock(Long id) {
        Product product = getProduct(id);
        return product.getStock();
    }

}
