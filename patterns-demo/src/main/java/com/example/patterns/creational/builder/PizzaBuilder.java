package com.example.patterns.creational.builder;

public class PizzaBuilder {
    private String size = "M";
    private boolean cheese;
    private boolean pepperoni;

    public PizzaBuilder size(String size) { this.size = size; return this; }
    public PizzaBuilder cheese(boolean v) { this.cheese = v; return this; }
    public PizzaBuilder pepperoni(boolean v) { this.pepperoni = v; return this; }

    public Pizza build() { return new Pizza(size, cheese, pepperoni); }
}


