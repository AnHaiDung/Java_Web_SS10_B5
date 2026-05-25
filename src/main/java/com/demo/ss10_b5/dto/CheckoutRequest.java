package com.demo.ss10_b5.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CheckoutRequest {
    private String orderCode;
    private Double amount;
}
