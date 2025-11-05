package com.example.patterns.creational.factory;

public class WebButton implements Button {
    @Override
    public void onClick() {
        System.out.println("WebButton clicked");
    }
}


