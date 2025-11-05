package com.example.patterns.creational.singleton;

import java.util.HashMap;
import java.util.Map;

public class Configuration {
    private static final Configuration INSTANCE = new Configuration();
    private final Map<String, String> values = new HashMap<>();

    private Configuration() {}

    public static Configuration get() { return INSTANCE; }

    public void set(String key, String value) { values.put(key, value); }

    public String get(String key) { return values.get(key); }
}


