package com.demo.ss10_b5.service;

import org.springframework.stereotype.Service;

@Service
public class PaymentService {
    public boolean processPayment(String orderCode, Double amount) {
        if (amount == null || amount <= 0) {
            return false;
        }

        return orderCode == null || !orderCode.startsWith("FAIL_PAY");
    }
}
