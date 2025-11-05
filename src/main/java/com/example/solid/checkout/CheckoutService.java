package com.example.solid.checkout;

import com.example.solid.notification.Notifier;
import com.example.solid.order.Order;
import com.example.solid.pricing.PricingStrategy;
import com.example.solid.reporting.InvoiceTotalsCalculator;

import java.math.BigDecimal;

public class CheckoutService {
    private final Notifier notifier;
    private final PricingStrategy pricingStrategy;
    private final InvoiceTotalsCalculator totalsCalculator = new InvoiceTotalsCalculator();

    public CheckoutService(Notifier notifier, PricingStrategy pricingStrategy) {
        this.notifier = notifier;
        this.pricingStrategy = pricingStrategy;
    }

    public BigDecimal checkout(String customerEmail, Order order) {
        BigDecimal subtotal = totalsCalculator.calculateSubtotal(order);
        BigDecimal total = pricingStrategy.total(subtotal);
        notifier.notify(customerEmail, "Order confirmed", "Your total is $" + total);
        return total;
    }
}


