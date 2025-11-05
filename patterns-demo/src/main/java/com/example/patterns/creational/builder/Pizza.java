package com.example.patterns.creational.builder;

public class Pizza {
    private final String size;
    private final boolean cheese;
    private final boolean pepperoni;

    public Pizza(String size, boolean cheese, boolean pepperoni) {
        this.size = size;
        this.cheese = cheese;
        this.pepperoni = pepperoni;
    }

    @Override
    public String toString() {
        return "Pizza{" +
                "size='" + size + '\'' +
                ", cheese=" + cheese +
                ", pepperoni=" + pepperoni +
                '}';
    }
}


