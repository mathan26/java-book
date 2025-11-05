package com.example.solid.pricing;

import java.math.BigDecimal;

public class NoDiscount implements PricingStrategy {
    @Override
    public BigDecimal total(BigDecimal subtotal) {
        return subtotal;
    }
}


