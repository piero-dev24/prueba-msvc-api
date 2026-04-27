package com.sistema.comercio.msvc_order.controller;


import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sistema.comercio.msvc_order.model.Order;
import com.sistema.comercio.msvc_order.security.JwtUtil;
import com.sistema.comercio.msvc_order.service.OrderService;


import reactor.core.publisher.Mono;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@RestController
@RequestMapping("/api/orders")
public class OrderController {
 private final OrderService orderService;
    private final JwtUtil     jwtUtil;

   

    // ── Crear orden
    @PostMapping
    public Mono<Order> createOrder(
            @RequestBody Order order,
            @RequestHeader("Authorization") String authHeader) {

        String token        = authHeader.substring(7);
        Long customerId     = jwtUtil.extractCustomerId(token);
        String customerName = jwtUtil.extractCustomerName(token);

        order.setCustomerId(customerId);
        order.setCustomerName(customerName);

        return orderService.createOrder(order);
    }
}
