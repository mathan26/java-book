package com.example.patterns.behavioral.template;

public abstract class DataParser {
    public final int parse(String input) {
        String[] lines = read(input);
        String[] cleaned = transform(lines);
        return count(cleaned);
    }

    protected String[] read(String input) { return input.split("\n"); }
    protected abstract String[] transform(String[] lines);
    protected int count(String[] lines) { return lines.length; }
}


