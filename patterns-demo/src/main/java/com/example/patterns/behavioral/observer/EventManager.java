package com.example.patterns.behavioral.observer;

import java.util.*;
import java.util.function.Consumer;

public class EventManager {
    private final Map<String, List<Consumer<String>>> listeners = new HashMap<>();

    public EventManager(String... eventTypes) {
        for (String t : eventTypes) listeners.put(t, new ArrayList<>());
    }

    public void subscribe(String eventType, Consumer<String> handler) {
        listeners.computeIfAbsent(eventType, k -> new ArrayList<>()).add(handler);
    }

    public void notify(String eventType, String data) {
        List<Consumer<String>> subs = listeners.getOrDefault(eventType, List.of());
        for (Consumer<String> h : subs) h.accept(data);
    }
}


