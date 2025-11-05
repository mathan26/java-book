package com.example.solid;

import com.example.solid.checkout.CheckoutService;
import com.example.solid.notification.EmailNotifier;
import com.example.solid.notification.Notifier;
import com.example.solid.order.LineItem;
import com.example.solid.order.Order;
import com.example.solid.pricing.NoDiscount;
import com.example.solid.pricing.PercentageDiscount;
import com.example.solid.pricing.PricingStrategy;
import com.example.solid.reporting.InvoicePrinter;
import com.example.solid.reporting.InvoiceTotalsCalculator;
import com.example.solid.geometry.Circle;
import com.example.solid.geometry.Rectangle;
import com.example.solid.geometry.Shape;

import java.math.BigDecimal;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        // SRP: separate calculation and printing responsibilities
        Order order = new Order(List.of(
                new LineItem("Book", new BigDecimal("12.50"), 2),
                new LineItem("Pen", new BigDecimal("1.20"), 5)
        ));

        InvoiceTotalsCalculator calculator = new InvoiceTotalsCalculator();
        BigDecimal subtotal = calculator.calculateSubtotal(order);

        InvoicePrinter printer = new InvoicePrinter();
        printer.printSubtotal(subtotal);

        // OCP: pricing via extensible strategies
        PricingStrategy noDiscount = new NoDiscount();
        PricingStrategy blackFriday = new PercentageDiscount(new BigDecimal("0.25"));
        System.out.println("Total (no discount): " + noDiscount.total(subtotal));
        System.out.println("Total (25% off):    " + blackFriday.total(subtotal));

        // DIP: service depends on Notifier abstraction
        Notifier notifier = new EmailNotifier();
        CheckoutService checkout = new CheckoutService(notifier, blackFriday);
        checkout.checkout("alice@example.com", order);

        // LSP: shapes adhere to the same contract
        List<Shape> shapes = List.of(new Rectangle(3, 4), new Circle(2));
        double totalArea = shapes.stream().mapToDouble(Shape::area).sum();
        System.out.println("Total area: " + totalArea);
    }
}


