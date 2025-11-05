package com.example.solid.order;

import java.util.List;

public class Order {
    private final List<LineItem> items;

    public Order(List<LineItem> items) {
        this.items = List.copyOf(items);
    }

    public List<LineItem> getItems() {
        return items;
    }
}


