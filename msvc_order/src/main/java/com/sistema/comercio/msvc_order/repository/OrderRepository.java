package com.sistema.comercio.msvc_order.repository;


import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;

import com.sistema.comercio.msvc_order.model.Order;

@Repository
public interface OrderRepository extends ReactiveMongoRepository<Order, String> {


}
