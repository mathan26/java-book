package com.example.thread.concurrent;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.Map;

/**
 * Concurrent Collections Examples
 * 
 * Demonstrates thread-safe collections:
 * - ConcurrentHashMap
 * - CopyOnWriteArrayList
 * - BlockingQueue
 * - ConcurrentLinkedQueue
 */
public class CollectionsExamples {
    
    public static void main(String[] args) {
        System.out.println("=== Concurrent Collections Examples ===\n");
        
        // Example 1: ConcurrentHashMap
        example1_ConcurrentHashMap();
        
        // Example 2: CopyOnWriteArrayList
        example2_CopyOnWriteArrayList();
        
        // Example 3: BlockingQueue
        example3_BlockingQueue();
        
        // Example 4: ConcurrentLinkedQueue
        example4_ConcurrentLinkedQueue();
        
        // Example 5: ConcurrentHashMap vs HashMap
        example5_ConcurrentHashMapVsHashMap();
    }
    
    /**
     * Example 1: ConcurrentHashMap - Thread-safe HashMap
     */
    private static void example1_ConcurrentHashMap() {
        System.out.println("Example 1: ConcurrentHashMap");
        System.out.println("---------------------------");
        
        ConcurrentHashMap<String, Integer> map = new ConcurrentHashMap<>();
        
        Thread thread1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                map.put("key" + i, i);
            }
        });
        
        Thread thread2 = new Thread(() -> {
            for (int i = 1000; i < 2000; i++) {
                map.put("key" + i, i);
            }
        });
        
        Thread thread3 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                map.compute("key" + i, (k, v) -> v != null ? v + 1 : 1);
            }
        });
        
        thread1.start();
        thread2.start();
        thread3.start();
        
        try {
            thread1.join();
            thread2.join();
            thread3.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        System.out.println("Map size: " + map.size());
        System.out.println("ConcurrentHashMap is thread-safe!\n");
    }
    
    /**
     * Example 2: CopyOnWriteArrayList - Thread-safe ArrayList
     */
    private static void example2_CopyOnWriteArrayList() {
        System.out.println("Example 2: CopyOnWriteArrayList");
        System.out.println("------------------------------");
        
        CopyOnWriteArrayList<String> list = new CopyOnWriteArrayList<>();
        
        Thread writer = new Thread(() -> {
            for (int i = 0; i < 10; i++) {
                list.add("Item" + i);
                System.out.println("Added: Item" + i);
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });
        
        Thread reader = new Thread(() -> {
            for (int i = 0; i < 10; i++) {
                System.out.println("Reading list size: " + list.size());
                list.forEach(item -> System.out.println("Read: " + item));
                try {
                    Thread.sleep(150);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });
        
        writer.start();
        reader.start();
        
        try {
            writer.join();
            reader.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        System.out.println("Final list size: " + list.size());
        System.out.println("CopyOnWriteArrayList is thread-safe!\n");
    }
    
    /**
     * Example 3: BlockingQueue - Thread-safe queue
     */
    private static void example3_BlockingQueue() {
        System.out.println("Example 3: BlockingQueue");
        System.out.println("------------------------");
        
        BlockingQueue<String> queue = new LinkedBlockingQueue<>(5);
        
        Thread producer = new Thread(() -> {
            for (int i = 0; i < 10; i++) {
                try {
                    queue.put("Item" + i);
                    System.out.println("Produced: Item" + i);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });
        
        Thread consumer = new Thread(() -> {
            for (int i = 0; i < 10; i++) {
                try {
                    String item = queue.take();
                    System.out.println("Consumed: " + item);
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });
        
        producer.start();
        consumer.start();
        
        try {
            producer.join();
            consumer.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        System.out.println("BlockingQueue is thread-safe!\n");
    }
    
    /**
     * Example 4: ConcurrentLinkedQueue - Lock-free queue
     */
    private static void example4_ConcurrentLinkedQueue() {
        System.out.println("Example 4: ConcurrentLinkedQueue");
        System.out.println("--------------------------------");
        
        ConcurrentLinkedQueue<String> queue = new ConcurrentLinkedQueue<>();
        
        Thread thread1 = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                queue.offer("Item" + i);
                System.out.println("Thread1 added: Item" + i);
            }
        });
        
        Thread thread2 = new Thread(() -> {
            for (int i = 5; i < 10; i++) {
                queue.offer("Item" + i);
                System.out.println("Thread2 added: Item" + i);
            }
        });
        
        Thread thread3 = new Thread(() -> {
            while (!queue.isEmpty() || thread1.isAlive() || thread2.isAlive()) {
                String item = queue.poll();
                if (item != null) {
                    System.out.println("Thread3 consumed: " + item);
                }
                try {
                    Thread.sleep(50);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });
        
        thread1.start();
        thread2.start();
        thread3.start();
        
        try {
            thread1.join();
            thread2.join();
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        System.out.println("Final queue size: " + queue.size());
        System.out.println("ConcurrentLinkedQueue is thread-safe!\n");
    }
    
    /**
     * Example 5: ConcurrentHashMap vs HashMap performance
     */
    private static void example5_ConcurrentHashMapVsHashMap() {
        System.out.println("Example 5: ConcurrentHashMap vs HashMap");
        System.out.println("--------------------------------------");
        
        ConcurrentHashMap<String, Integer> concurrentMap = new ConcurrentHashMap<>();
        Map<String, Integer> regularMap = new java.util.HashMap<>();
        
        // Test ConcurrentHashMap
        long start = System.currentTimeMillis();
        Thread thread1 = new Thread(() -> {
            for (int i = 0; i < 10000; i++) {
                concurrentMap.put("key" + i, i);
            }
        });
        
        Thread thread2 = new Thread(() -> {
            for (int i = 10000; i < 20000; i++) {
                concurrentMap.put("key" + i, i);
            }
        });
        
        thread1.start();
        thread2.start();
        
        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        long concurrentTime = System.currentTimeMillis() - start;
        
        // Test HashMap (not thread-safe, but for comparison)
        start = System.currentTimeMillis();
        for (int i = 0; i < 20000; i++) {
            regularMap.put("key" + i, i);
        }
        long regularTime = System.currentTimeMillis() - start;
        
        System.out.println("ConcurrentHashMap (2 threads): " + concurrentTime + "ms");
        System.out.println("HashMap (single thread): " + regularTime + "ms");
        System.out.println("ConcurrentHashMap size: " + concurrentMap.size());
        System.out.println("HashMap is NOT thread-safe for concurrent access!\n");
    }
}

