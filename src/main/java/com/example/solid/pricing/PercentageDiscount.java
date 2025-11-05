package com.example.solid.pricing;

import java.math.BigDecimal;

public class PercentageDiscount implements PricingStrategy {
    private final BigDecimal percentOff;

    public PercentageDiscount(BigDecimal percentOff) {
        if (percentOff.compareTo(BigDecimal.ZERO) < 0 || percentOff.compareTo(BigDecimal.ONE) > 0) {
            throw new IllegalArgumentException("percentOff must be between 0 and 1");
        }
        this.percentOff = percentOff;
    }

    @Override
    public BigDecimal total(BigDecimal subtotal) {
        BigDecimal discount = subtotal.multiply(percentOff);
        return subtotal.subtract(discount);
    }
}


