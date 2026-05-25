package com.demo.ss10_b5.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.demo.ss10_b5.dto.CheckoutRequest;
import com.demo.ss10_b5.exception.CheckoutException;
import com.demo.ss10_b5.model.Order;
import com.demo.ss10_b5.model.OrderStatus;

@Service
public class CheckoutService {
    private static final Logger logger = LoggerFactory.getLogger(CheckoutService.class);

    private final OrderService orderService;
    private final PaymentService paymentService;
    private final InventoryService inventoryService;

    public CheckoutService(
            OrderService orderService,
            PaymentService paymentService,
            InventoryService inventoryService
    ) {
        this.orderService = orderService;
        this.paymentService = paymentService;
        this.inventoryService = inventoryService;
    }

    public Order checkout(CheckoutRequest request) {
        if (request.getOrderCode() == null || request.getOrderCode().isBlank()) {
            throw new CheckoutException("orderCode is required");
        }

        logger.info("Checkout started, orderCode={}, amount={}", request.getOrderCode(), request.getAmount());

        Order order = orderService.createPendingOrder(request.getOrderCode(), request.getAmount());
        boolean paid = paymentService.processPayment(order.getOrderCode(), order.getTotalAmount());

        if (!paid) {
            order.setStatus(OrderStatus.FAILED);
            throw new CheckoutException("Payment failed for order: " + order.getOrderCode());
        }

        inventoryService.deductStock(order.getOrderCode());
        order.setStatus(OrderStatus.SUCCESS);

        logger.info("Checkout success, orderCode={}", order.getOrderCode());
        return order;
    }
}
