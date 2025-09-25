package com.example.baitap7.service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.example.baitap7.entity.Product;

public interface ProductService {
	List<Product> getAllProducts();
	Optional<Product> getProductById(Long id);
	Product saveProduct(Product product);
	Product updateProduct(Long id, Product product);
	void deleteProduct(Long id);
	Page<Product> getAllProducts(Pageable pageable);
}


