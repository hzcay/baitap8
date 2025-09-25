package com.example.baitap7.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.baitap7.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}


