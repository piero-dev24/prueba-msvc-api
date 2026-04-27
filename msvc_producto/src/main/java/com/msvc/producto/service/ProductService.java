package com.msvc.producto.service;

import com.msvc.producto.model.Product;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ProductService {

    Flux<Product> findAll();
    Mono<Product> findById(Long id);
    Mono<Product> save(Product product);
    Mono<Void> deleteById(Long id);
}
