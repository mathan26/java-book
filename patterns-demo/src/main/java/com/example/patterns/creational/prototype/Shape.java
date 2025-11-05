package com.example.patterns.creational.prototype;

public interface Shape extends Cloneable {
    Shape clone();
    double area();
}


