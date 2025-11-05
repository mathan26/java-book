package com.example.solid.reporting;

import java.math.BigDecimal;

public class InvoicePrinter {
    public void printSubtotal(BigDecimal subtotal) {
        System.out.println("Subtotal: $" + subtotal);
    }
}


