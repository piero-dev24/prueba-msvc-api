package com.msvc.producto.controller;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.msvc.producto.model.Product;
import com.msvc.producto.service.ProductService;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;




@AllArgsConstructor
@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    
    @GetMapping()
    public Flux<Product> findAll() {
        return productService.findAll();
    }   

    @GetMapping("/{id}")
     public Mono<Product> findById(@PathVariable Long id) {
        return productService.findById(id);
    }
    
    @PostMapping()
    public Mono<Product> save(@RequestBody @Valid  Product product) {
        return productService.save(product);
    }

    @DeleteMapping("/{id}")
     public Mono<Void> deleteById(@PathVariable Long id) {
        return productService.deleteById(id);
    }
}