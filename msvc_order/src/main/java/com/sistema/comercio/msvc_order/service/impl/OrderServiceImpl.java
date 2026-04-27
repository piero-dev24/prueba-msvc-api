package com.sistema.comercio.msvc_order.service.impl;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.sistema.comercio.msvc_order.dto.CustomerDTO;
import com.sistema.comercio.msvc_order.dto.ProductDTO;
import com.sistema.comercio.msvc_order.enums.OrderStatus;
import com.sistema.comercio.msvc_order.enums.PaymentStatus;
import com.sistema.comercio.msvc_order.model.Order;
import com.sistema.comercio.msvc_order.model.OrderItem;
import com.sistema.comercio.msvc_order.repository.OrderRepository;
import com.sistema.comercio.msvc_order.service.OrderService;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService{

    private final OrderRepository orderRepository;
    
    @Qualifier("productWebClient") // ← importante
    private final WebClient webClient;

   @Override
public Mono<Order> createOrder(Order order) {
    return Flux.fromIterable(order.getItems())
.flatMap(item ->
    webClient.get()
        .uri("/api/products/" + item.getProductId())
        .retrieve()
        .bodyToMono(ProductDTO.class)

        // 🔥 AQUÍ VA
        .doOnNext(product -> {
            System.out.println("PRODUCTO: " + product);
            System.out.println("PRICE: " + product.getPrice());
        })

        .map(product -> {
            item.setProductName(product.getName());
            item.setUnitPrice(product.getPrice());
            item.setSubtotal(
                product.getPrice()
                    .multiply(BigDecimal.valueOf(item.getQuantity()))
            );
            return item;
        })
)
        .collectList()
        .map(items -> {
            BigDecimal total = items.stream()
                .map(OrderItem::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

            order.setItems(items);
            order.setTotal(total);
            order.setStatus(OrderStatus.PENDING);
            order.setPaymentStatus(PaymentStatus.PENDING);
            order.setCreatedAt(LocalDateTime.now());
            return order;
        })
        .flatMap(orderRepository::save);
}
    @Override
    public Mono<Order> getOrderById(String id) {
        return orderRepository.findById(id)
                .switchIfEmpty(Mono.error(new RuntimeException("Order no encontrada")));
    }

    @Override
    public Flux<Order> getAllOrders() {
         return orderRepository.findAll();
    }



}
