package com.example.solid.order;

import java.math.BigDecimal;

public class LineItem {
    private final String name;
    private final BigDecimal unitPrice;
    private final int quantity;

    public LineItem(String name, BigDecimal unitPrice, int quantity) {
        this.name = name;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public int getQuantity() {
        return quantity;
    }
}


