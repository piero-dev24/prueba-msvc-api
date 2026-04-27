package com.msvc.producto.repository;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;

import com.msvc.producto.model.Product;

public interface ProductRepository extends ReactiveCrudRepository<Product, Long> {

}
