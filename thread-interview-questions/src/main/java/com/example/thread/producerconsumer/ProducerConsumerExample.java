package com.example.thread.producerconsumer;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ArrayBlockingQueue;

/**
 * Producer-Consumer Examples
 * 
 * Demonstrates Producer-Consumer pattern:
 * - Using BlockingQueue
 * - Using wait/notify
 * - Multiple producers and consumers
 */
public class ProducerConsumerExample {
    
    public static void main(String[] args) {
        System.out.println("=== Producer-Consumer Examples ===\n");
        
        // Example 1: Producer-Consumer with BlockingQueue
        example1_BlockingQueue();
        
        // Example 2: Producer-Consumer with wait/notify
        example2_WaitNotify();
        
        // Example 3: Multiple producers and consumers
        example3_MultipleProducersConsumers();
    }
    
    /**
     * Example 1: Producer-Consumer with BlockingQueue
     */
    private static void example1_BlockingQueue() {
        System.out.println("Example 1: Producer-Consumer with BlockingQueue");
        System.out.println("----------------------------------------------");
        
        BlockingQueue<Integer> queue = new LinkedBlockingQueue<>(5);
        
        Thread producer = new Thread(() -> {
            for (int i = 0; i < 10; i++) {
                try {
                    queue.put(i);
                    System.out.println("Produced: " + i);
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }, "Producer");
        
        Thread consumer = new Thread(() -> {
            for (int i = 0; i < 10; i++) {
                try {
                    int value = queue.take();
                    System.out.println("Consumed: " + value);
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }, "Consumer");
        
        producer.start();
        consumer.start();
        
        try {
            producer.join();
            consumer.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println();
    }
    
    /**
     * Example 2: Producer-Consumer with wait/notify
     */
    private static void example2_WaitNotify() {
        System.out.println("Example 2: Producer-Consumer with wait/notify");
        System.out.println("---------------------------------------------");
        
        SharedBuffer buffer = new SharedBuffer(5);
        
        Thread producer = new Thread(() -> {
            for (int i = 0; i < 10; i++) {
                try {
                    buffer.produce(i);
                    System.out.println("Produced: " + i);
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }, "Producer");
        
        Thread consumer = new Thread(() -> {
            for (int i = 0; i < 10; i++) {
                try {
                    int value = buffer.consume();
                    System.out.println("Consumed: " + value);
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }, "Consumer");
        
        producer.start();
        consumer.start();
        
        try {
            producer.join();
            consumer.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println();
    }
    
    /**
     * Example 3: Multiple producers and consumers
     */
    private static void example3_MultipleProducersConsumers() {
        System.out.println("Example 3: Multiple Producers and Consumers");
        System.out.println("---------------------------------------------");
        
        BlockingQueue<String> queue = new ArrayBlockingQueue<>(10);
        
        // Multiple producers
        Thread producer1 = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                try {
                    String item = "Item-P1-" + i;
                    queue.put(item);
                    System.out.println("Producer1 produced: " + item);
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }, "Producer1");
        
        Thread producer2 = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                try {
                    String item = "Item-P2-" + i;
                    queue.put(item);
                    System.out.println("Producer2 produced: " + item);
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }, "Producer2");
        
        // Multiple consumers
        Thread consumer1 = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                try {
                    String item = queue.take();
                    System.out.println("Consumer1 consumed: " + item);
                    Thread.sleep(150);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }, "Consumer1");
        
        Thread consumer2 = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                try {
                    String item = queue.take();
                    System.out.println("Consumer2 consumed: " + item);
                    Thread.sleep(150);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }, "Consumer2");
        
        producer1.start();
        producer2.start();
        consumer1.start();
        consumer2.start();
        
        try {
            producer1.join();
            producer2.join();
            consumer1.join();
            consumer2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println();
    }
    
    /**
     * Shared buffer using wait/notify
     */
    static class SharedBuffer {
        private final java.util.Queue<Integer> buffer;
        private final int capacity;
        
        public SharedBuffer(int capacity) {
            this.buffer = new java.util.LinkedList<>();
            this.capacity = capacity;
        }
        
        public synchronized void produce(int item) throws InterruptedException {
            while (buffer.size() >= capacity) {
                System.out.println("Buffer full, producer waiting...");
                wait();
            }
            buffer.offer(item);
            notifyAll();
        }
        
        public synchronized int consume() throws InterruptedException {
            while (buffer.isEmpty()) {
                System.out.println("Buffer empty, consumer waiting...");
                wait();
            }
            int item = buffer.poll();
            notifyAll();
            return item;
        }
    }
}

