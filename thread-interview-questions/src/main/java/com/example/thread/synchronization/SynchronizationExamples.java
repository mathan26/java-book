package com.example.thread.synchronization;

/**
 * Synchronization Examples
 * 
 * Demonstrates thread synchronization:
 * - Synchronized methods
 * - Synchronized blocks
 * - Thread safety
 * - Race conditions
 */
public class SynchronizationExamples {
    
    private static int counter = 0;
    private static int unsafeCounter = 0;
    
    public static void main(String[] args) {
        System.out.println("=== Synchronization Examples ===\n");
        
        // Example 1: Race condition without synchronization
        example1_RaceCondition();
        
        // Example 2: Synchronized method
        example2_SynchronizedMethod();
        
        // Example 3: Synchronized block
        example3_SynchronizedBlock();
        
        // Example 4: Static synchronized method
        example4_StaticSynchronized();
        
        // Example 5: Thread-safe counter
        example5_ThreadSafeCounter();
    }
    
    /**
     * Example 1: Race condition - Without synchronization
     */
    private static void example1_RaceCondition() {
        System.out.println("Example 1: Race Condition (Without Synchronization)");
        System.out.println("---------------------------------------------------");
        
        unsafeCounter = 0;
        
        Thread thread1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                unsafeCounter++; // Not thread-safe
            }
        });
        
        Thread thread2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                unsafeCounter++; // Not thread-safe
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
        
        System.out.println("Expected: 2000, Actual: " + unsafeCounter);
        System.out.println("Race condition occurred! Value is not 2000\n");
    }
    
    /**
     * Example 2: Synchronized method - Thread-safe
     */
    private static void example2_SynchronizedMethod() {
        System.out.println("Example 2: Synchronized Method");
        System.out.println("-----------------------------");
        
        counter = 0;
        Counter counterObj = new Counter();
        
        Thread thread1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                counterObj.increment(); // Thread-safe
            }
        });
        
        Thread thread2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                counterObj.increment(); // Thread-safe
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
        
        System.out.println("Counter value: " + counterObj.getCount());
        System.out.println("Expected: 2000, Actual: " + counterObj.getCount());
        System.out.println("Thread-safe! Value is correct\n");
    }
    
    /**
     * Example 3: Synchronized block - Fine-grained locking
     */
    private static void example3_SynchronizedBlock() {
        System.out.println("Example 3: Synchronized Block");
        System.out.println("-----------------------------");
        
        counter = 0;
        Object lock = new Object();
        
        Thread thread1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                synchronized (lock) {
                    counter++; // Thread-safe with synchronized block
                }
            }
        });
        
        Thread thread2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                synchronized (lock) {
                    counter++; // Thread-safe with synchronized block
                }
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
        
        System.out.println("Counter value: " + counter);
        System.out.println("Expected: 2000, Actual: " + counter);
        System.out.println("Thread-safe with synchronized block!\n");
    }
    
    /**
     * Example 4: Static synchronized method
     */
    private static void example4_StaticSynchronized() {
        System.out.println("Example 4: Static Synchronized Method");
        System.out.println("------------------------------------");
        
        counter = 0;
        
        Thread thread1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                incrementCounter(); // Static synchronized method
            }
        });
        
        Thread thread2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                incrementCounter(); // Static synchronized method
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
        
        System.out.println("Counter value: " + counter);
        System.out.println("Expected: 2000, Actual: " + counter);
        System.out.println("Thread-safe with static synchronized method!\n");
    }
    
    /**
     * Example 5: Thread-safe counter implementation
     */
    private static void example5_ThreadSafeCounter() {
        System.out.println("Example 5: Thread-Safe Counter");
        System.out.println("------------------------------");
        
        ThreadSafeCounter tsCounter = new ThreadSafeCounter();
        
        Thread thread1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                tsCounter.increment();
            }
        });
        
        Thread thread2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                tsCounter.increment();
            }
        });
        
        Thread thread3 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                tsCounter.decrement();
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
        
        System.out.println("Counter value: " + tsCounter.getCount());
        System.out.println("Expected: 1000 (2000 increments - 1000 decrements)");
        System.out.println("Thread-safe counter works correctly!\n");
    }
    
    // Static synchronized method
    private static synchronized void incrementCounter() {
        counter++;
    }
    
    // Thread-safe counter class
    static class Counter {
        private int count = 0;
        
        public synchronized void increment() {
            count++;
        }
        
        public synchronized int getCount() {
            return count;
        }
    }
    
    // Thread-safe counter with multiple operations
    static class ThreadSafeCounter {
        private int count = 0;
        
        public synchronized void increment() {
            count++;
        }
        
        public synchronized void decrement() {
            count--;
        }
        
        public synchronized int getCount() {
            return count;
        }
    }
}

