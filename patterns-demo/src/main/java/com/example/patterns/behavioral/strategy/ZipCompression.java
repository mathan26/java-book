package com.example.patterns.behavioral.strategy;

public class ZipCompression implements CompressionStrategy {
    @Override
    public String compress(String filePath) { return "zip:" + filePath; }
}


