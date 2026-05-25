package com.demo.ss10_b5.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Order {
    private Long id;
    private String orderCode;
    private Double totalAmount;
    private OrderStatus status;
}
