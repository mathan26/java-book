package com.example.solid.pricing;

import java.math.BigDecimal;

public interface PricingStrategy {
    BigDecimal total(BigDecimal subtotal);
}


