package com.demo.ss10_b5.service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.demo.ss10_b5.exception.CheckoutException;

@Service
public class InventoryService {
    private static final Logger logger = LoggerFactory.getLogger(InventoryService.class);

    private final Map<String, Integer> stockByOrderCode = new ConcurrentHashMap<>();

    public InventoryService() {
        stockByOrderCode.put("ORDER001", 5);
        stockByOrderCode.put("ORDER002", 2);
        stockByOrderCode.put("FAIL_PAY001", 3);
    }

    public void deductStock(String orderCode) {
        Integer currentStock = stockByOrderCode.get(orderCode);

        if (currentStock == null) {
            logger.info("Inventory item not found, orderCode={}", orderCode);
            throw new CheckoutException("Inventory item not found: " + orderCode);
        }

        if (currentStock <= 0) {
            logger.info("Inventory item out of stock, orderCode={}", orderCode);
            throw new CheckoutException("Inventory item out of stock: " + orderCode);
        }

        stockByOrderCode.put(orderCode, currentStock - 1);
        logger.info("Inventory deducted, orderCode={}, remainingStock={}", orderCode, currentStock - 1);
    }
}
