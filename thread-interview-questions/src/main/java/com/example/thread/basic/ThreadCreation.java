package com.example.thread.basic;

/**
 * Thread Creation Examples
 * 
 * Demonstrates different ways to create threads in Java:
 * 1. Extending Thread class
 * 2. Implementing Runnable interface
 * 3. Using Lambda expressions
 * 4. Anonymous inner classes
 */
public class ThreadCreation {
    
    public static void main(String[] args) {
        System.out.println("=== Thread Creation Examples ===\n");
        
        // Example 1: Extending Thread class
        example1_ExtendingThread();
        
        // Example 2: Implementing Runnable interface
        example2_ImplementingRunnable();
        
        // Example 3: Using Lambda expression
        example3_LambdaExpression();
        
        // Example 4: Anonymous inner class
        example4_AnonymousClass();
        
        // Example 5: Multiple threads
        example5_MultipleThreads();
    }
    
    /**
     * Example 1: Creating thread by extending Thread class
     */
    private static void example1_ExtendingThread() {
        System.out.println("Example 1: Extending Thread Class");
        System.out.println("---------------------------------");
        
        MyThread thread = new MyThread();
        thread.start(); // Starts a new thread
        
        try {
            thread.join(); // Wait for thread to complete
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println();
    }
    
    /**
     * Example 2: Creating thread by implementing Runnable interface
     */
    private static void example2_ImplementingRunnable() {
        System.out.println("Example 2: Implementing Runnable Interface");
        System.out.println("------------------------------------------");
        
        MyRunnable runnable = new MyRunnable();
        Thread thread = new Thread(runnable);
        thread.start();
        
        try {
            thread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println();
    }
    
    /**
     * Example 3: Using Lambda expression (Java 8+)
     */
    private static void example3_LambdaExpression() {
        System.out.println("Example 3: Using Lambda Expression");
        System.out.println("-----------------------------------");
        
        Thread thread = new Thread(() -> {
            System.out.println("Thread running using Lambda: " + Thread.currentThread().getName());
        });
        thread.start();
        
        try {
            thread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println();
    }
    
    /**
     * Example 4: Using Anonymous inner class
     */
    private static void example4_AnonymousClass() {
        System.out.println("Example 4: Using Anonymous Inner Class");
        System.out.println("--------------------------------------");
        
        Thread thread = new Thread(new Runnable() {
            @Override
            public void run() {
                System.out.println("Thread running using Anonymous class: " + Thread.currentThread().getName());
            }
        });
        thread.start();
        
        try {
            thread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println();
    }
    
    /**
     * Example 5: Creating multiple threads
     */
    private static void example5_MultipleThreads() {
        System.out.println("Example 5: Multiple Threads");
        System.out.println("----------------------------");
        
        for (int i = 1; i <= 5; i++) {
            final int threadNumber = i;
            Thread thread = new Thread(() -> {
                System.out.println("Thread " + threadNumber + " is running: " + Thread.currentThread().getName());
                try {
                    Thread.sleep(100); // Simulate some work
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            });
            thread.start();
        }
        
        // Wait a bit for all threads to complete
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println();
    }
    
    /**
     * Custom Thread class extending Thread
     */
    static class MyThread extends Thread {
        @Override
        public void run() {
            System.out.println("Thread running by extending Thread class: " + Thread.currentThread().getName());
        }
    }
    
    /**
     * Custom Runnable implementation
     */
    static class MyRunnable implements Runnable {
        @Override
        public void run() {
            System.out.println("Thread running by implementing Runnable: " + Thread.currentThread().getName());
        }
    }
}

