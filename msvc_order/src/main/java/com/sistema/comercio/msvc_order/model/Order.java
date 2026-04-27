package com.sistema.comercio.msvc_order.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.sistema.comercio.msvc_order.enums.OrderStatus;
import com.sistema.comercio.msvc_order.enums.PaymentStatus;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "orders")
public class Order {
  @Id
    private String          id;
    private Long           customerId;
    private String         customerName;
    private List<OrderItem> items;
    private BigDecimal     total;
    private OrderStatus    status;
    private PaymentStatus  paymentStatus;

    @CreatedDate
    private LocalDateTime createdAt;
}
