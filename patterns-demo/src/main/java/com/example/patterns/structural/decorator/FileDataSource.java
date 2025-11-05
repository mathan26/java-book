package com.example.patterns.structural.decorator;

public class FileDataSource implements DataSource {
    private final String path;
    private String inMemory; // simplified for demo

    public FileDataSource(String path) { this.path = path; }

    @Override
    public void write(String data) { this.inMemory = data; }

    @Override
    public String read() { return inMemory; }
}


