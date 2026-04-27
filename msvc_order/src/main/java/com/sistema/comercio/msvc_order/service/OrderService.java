package com.sistema.comercio.msvc_order.service;



import com.sistema.comercio.msvc_order.model.Order;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface OrderService {

  Mono<Order> createOrder(Order order);

    Mono<Order> getOrderById(String id);

    Flux<Order> getAllOrders();
}
