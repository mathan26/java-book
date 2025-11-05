package com.example.thread.pool;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.Future;

/**
 * Thread Pool Examples
 * 
 * Demonstrates different types of thread pools:
 * - FixedThreadPool
 * - CachedThreadPool
 * - ScheduledThreadPool
 * - SingleThreadExecutor
 * - Custom ThreadPoolExecutor
 */
public class ThreadPoolExamples {
    
    public static void main(String[] args) {
        System.out.println("=== Thread Pool Examples ===\n");
        
        // Example 1: FixedThreadPool
        example1_FixedThreadPool();
        
        // Example 2: CachedThreadPool
        example2_CachedThreadPool();
        
        // Example 3: ScheduledThreadPool
        example3_ScheduledThreadPool();
        
        // Example 4: SingleThreadExecutor
        example4_SingleThreadExecutor();
        
        // Example 5: Custom ThreadPoolExecutor
        example5_CustomThreadPool();
        
        // Example 6: Future with ExecutorService
        example6_FutureWithExecutor();
    }
    
    /**
     * Example 1: FixedThreadPool - Fixed number of threads
     */
    private static void example1_FixedThreadPool() {
        System.out.println("Example 1: FixedThreadPool");
        System.out.println("--------------------------");
        
        ExecutorService executor = Executors.newFixedThreadPool(3);
        
        for (int i = 0; i < 5; i++) {
            final int taskId = i;
            executor.submit(() -> {
                System.out.println("Task " + taskId + " executed by: " + Thread.currentThread().getName());
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            });
        }
        
        executor.shutdown();
        
        try {
            executor.awaitTermination(5, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println();
    }
    
    /**
     * Example 2: CachedThreadPool - Creates threads as needed
     */
    private static void example2_CachedThreadPool() {
        System.out.println("Example 2: CachedThreadPool");
        System.out.println("---------------------------");
        
        ExecutorService executor = Executors.newCachedThreadPool();
        
        for (int i = 0; i < 10; i++) {
            final int taskId = i;
            executor.submit(() -> {
                System.out.println("Task " + taskId + " executed by: " + Thread.currentThread().getName());
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            });
        }
        
        executor.shutdown();
        
        try {
            executor.awaitTermination(5, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println();
    }
    
    /**
     * Example 3: ScheduledThreadPool - Schedule tasks
     */
    private static void example3_ScheduledThreadPool() {
        System.out.println("Example 3: ScheduledThreadPool");
        System.out.println("------------------------------");
        
        ScheduledExecutorService executor = Executors.newScheduledThreadPool(2);
        
        // Schedule task to run after delay
        executor.schedule(() -> {
            System.out.println("Task executed after 1 second delay");
        }, 1, TimeUnit.SECONDS);
        
        // Schedule task to run periodically
        executor.scheduleAtFixedRate(() -> {
            System.out.println("Periodic task executed: " + System.currentTimeMillis());
        }, 0, 500, TimeUnit.MILLISECONDS);
        
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        executor.shutdown();
        System.out.println();
    }
    
    /**
     * Example 4: SingleThreadExecutor - Single thread execution
     */
    private static void example4_SingleThreadExecutor() {
        System.out.println("Example 4: SingleThreadExecutor");
        System.out.println("-------------------------------");
        
        ExecutorService executor = Executors.newSingleThreadExecutor();
        
        for (int i = 0; i < 5; i++) {
            final int taskId = i;
            executor.submit(() -> {
                System.out.println("Task " + taskId + " executed by: " + Thread.currentThread().getName());
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            });
        }
        
        executor.shutdown();
        
        try {
            executor.awaitTermination(5, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println();
    }
    
    /**
     * Example 5: Custom ThreadPoolExecutor
     */
    private static void example5_CustomThreadPool() {
        System.out.println("Example 5: Custom ThreadPoolExecutor");
        System.out.println("------------------------------------");
        
        ThreadPoolExecutor executor = new ThreadPoolExecutor(
            2, // corePoolSize
            4, // maximumPoolSize
            60L, TimeUnit.SECONDS, // keepAliveTime
            new java.util.concurrent.LinkedBlockingQueue<>() // workQueue
        );
        
        for (int i = 0; i < 6; i++) {
            final int taskId = i;
            executor.submit(() -> {
                System.out.println("Task " + taskId + " executed by: " + Thread.currentThread().getName());
                System.out.println("Active threads: " + executor.getActiveCount());
                System.out.println("Pool size: " + executor.getPoolSize());
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            });
        }
        
        executor.shutdown();
        
        try {
            executor.awaitTermination(10, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println();
    }
    
    /**
     * Example 6: Future with ExecutorService
     */
    private static void example6_FutureWithExecutor() {
        System.out.println("Example 6: Future with ExecutorService");
        System.out.println("--------------------------------------");
        
        ExecutorService executor = Executors.newFixedThreadPool(3);
        
        Future<Integer> future1 = executor.submit(() -> {
            Thread.sleep(1000);
            return 10;
        });
        
        Future<Integer> future2 = executor.submit(() -> {
            Thread.sleep(2000);
            return 20;
        });
        
        Future<Integer> future3 = executor.submit(() -> {
            Thread.sleep(1500);
            return 30;
        });
        
        try {
            System.out.println("Future1 result: " + future1.get());
            System.out.println("Future2 result: " + future2.get());
            System.out.println("Future3 result: " + future3.get());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        executor.shutdown();
        System.out.println();
    }
}

