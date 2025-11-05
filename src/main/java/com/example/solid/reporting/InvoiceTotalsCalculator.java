package com.example.solid.reporting;

import com.example.solid.order.LineItem;
import com.example.solid.order.Order;

import java.math.BigDecimal;

public class InvoiceTotalsCalculator {
    public BigDecimal calculateSubtotal(Order order) {
        return order.getItems().stream()
                .map(this::lineTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    private BigDecimal lineTotal(LineItem item) {
        return item.getUnitPrice().multiply(BigDecimal.valueOf(item.getQuantity()));
    }
}


