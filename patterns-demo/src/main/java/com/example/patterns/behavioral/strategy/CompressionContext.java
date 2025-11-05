package com.example.patterns.behavioral.strategy;

public class CompressionContext {
    private CompressionStrategy strategy;
    public CompressionContext(CompressionStrategy strategy) { this.strategy = strategy; }
    public void setStrategy(CompressionStrategy strategy) { this.strategy = strategy; }
    public String compress(String path) { return strategy.compress(path); }
}


