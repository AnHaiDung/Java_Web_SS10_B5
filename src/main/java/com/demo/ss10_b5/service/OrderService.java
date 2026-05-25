package com.demo.ss10_b5.service;

import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

import com.demo.ss10_b5.model.Order;
import com.demo.ss10_b5.model.OrderStatus;

@Service
public class OrderService {
    private final AtomicLong nextId = new AtomicLong(1);

    public Order createPendingOrder(String orderCode, Double amount) {
        return new Order(nextId.getAndIncrement(), orderCode, amount, OrderStatus.PENDING);
    }
}
