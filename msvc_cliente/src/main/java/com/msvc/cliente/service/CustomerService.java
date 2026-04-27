package com.msvc.cliente.service;

import com.msvc.cliente.dto.LoginRequest;
import com.msvc.cliente.dto.LoginResponse;
import com.msvc.cliente.model.Customer;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface CustomerService {


    Flux<Customer> findAll();

    Mono<Customer> findById(Long id);

    Mono<Customer> save(Customer customer);

    Mono<Void> deleteById(Long id);

    Mono<LoginResponse> login(LoginRequest request);



}
