package com.example.patterns.creational.factory;

public abstract class Dialog {
    public Button render() {
        Button button = createButton();
        System.out.println("Rendering dialog with a button");
        return button;
    }

    protected abstract Button createButton();
}


