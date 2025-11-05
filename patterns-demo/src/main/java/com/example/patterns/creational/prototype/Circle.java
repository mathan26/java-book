package com.example.patterns.creational.prototype;

public class Circle implements Shape {
    private final double radius;

    public Circle(double radius) { this.radius = radius; }

    @Override
    public Shape clone() { return new Circle(radius); }

    @Override
    public double area() { return Math.PI * radius * radius; }
}


