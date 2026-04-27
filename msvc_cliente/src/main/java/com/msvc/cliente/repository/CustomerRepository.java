package com.msvc.cliente.repository;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

import com.msvc.cliente.model.Customer;


import reactor.core.publisher.Mono;

@Repository
public interface CustomerRepository  extends ReactiveCrudRepository<Customer, Long> {

 
   Mono<Customer> findByEmail(String email);

}
