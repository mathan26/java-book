package com.example.patterns.creational.factory;

public class WebDialog extends Dialog {
    @Override
    protected Button createButton() {
        return new WebButton();
    }
}


