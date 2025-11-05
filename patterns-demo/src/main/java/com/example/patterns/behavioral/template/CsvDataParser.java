package com.example.patterns.behavioral.template;

import java.util.Arrays;

public class CsvDataParser extends DataParser {
    @Override
    protected String[] transform(String[] lines) {
        return Arrays.stream(lines)
                .map(line -> line.replace(",", "|"))
                .toArray(String[]::new);
    }
}


