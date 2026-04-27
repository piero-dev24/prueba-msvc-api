package com.msvc.cliente.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.msvc.cliente.dto.LoginRequest;
import com.msvc.cliente.dto.LoginResponse;
import com.msvc.cliente.model.Customer;
import com.msvc.cliente.service.CustomerService;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@AllArgsConstructor
@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService customerService;



    @GetMapping
    public Flux<Customer> findAll() {
        return customerService.findAll();
    }

    @PostMapping("/register")
    public Mono<Customer> save(@RequestBody @Valid  Customer customer) {
        return customerService.save(customer);
    }


     @GetMapping("/{id}")
    public Mono<Customer> findById(@PathVariable Long id) {
        return customerService.findById(id);
    }

    @DeleteMapping("/{id}")
    public Mono<Void> deleteById(@PathVariable Long id) {
        return customerService.deleteById(id);
    }

    @PostMapping("/login")                                    
    public Mono<LoginResponse> login(@RequestBody LoginRequest request) {
        return customerService.login(request);
    }


}
