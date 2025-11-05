package com.example.thread.advanced;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.Semaphore;
import java.util.concurrent.Phaser;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveTask;
import java.util.stream.IntStream;

/**
 * Advanced Concurrency Examples
 * 
 * Demonstrates advanced concurrency concepts:
 * - CompletableFuture
 * - CountDownLatch
 * - CyclicBarrier
 * - Semaphore
 * - Phaser
 * - ForkJoinPool
 */
public class AdvancedConcurrencyExamples {
    
    public static void main(String[] args) {
        System.out.println("=== Advanced Concurrency Examples ===\n");
        
        // Example 1: CompletableFuture
        example1_CompletableFuture();
        
        // Example 2: CountDownLatch
        example2_CountDownLatch();
        
        // Example 3: CyclicBarrier
        example3_CyclicBarrier();
        
        // Example 4: Semaphore
        example4_Semaphore();
        
        // Example 5: Phaser
        example5_Phaser();
        
        // Example 6: ForkJoinPool
        example6_ForkJoinPool();
    }
    
    /**
     * Example 1: CompletableFuture - Asynchronous programming
     */
    private static void example1_CompletableFuture() {
        System.out.println("Example 1: CompletableFuture");
        System.out.println("----------------------------");
        
        CompletableFuture<String> future1 = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            return "Hello";
        });
        
        CompletableFuture<String> future2 = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            return "World";
        });
        
        CompletableFuture<String> combined = future1.thenCombine(future2, (a, b) -> a + " " + b);
        
        try {
            System.out.println("Result: " + combined.get());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Chaining
        CompletableFuture.supplyAsync(() -> 10)
            .thenApply(x -> x * 2)
            .thenApply(x -> x + 5)
            .thenAccept(result -> System.out.println("Chained result: " + result));
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println();
    }
    
    /**
     * Example 2: CountDownLatch - One-time synchronization
     */
    private static void example2_CountDownLatch() {
        System.out.println("Example 2: CountDownLatch");
        System.out.println("-------------------------");
        
        CountDownLatch latch = new CountDownLatch(3);
        
        for (int i = 0; i < 3; i++) {
            final int taskId = i;
            new Thread(() -> {
                try {
                    Thread.sleep(1000);
                    System.out.println("Task " + taskId + " completed");
                    latch.countDown();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }).start();
        }
        
        try {
            System.out.println("Main thread waiting for all tasks...");
            latch.await();
            System.out.println("All tasks completed! Main thread continues.");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println();
    }
    
    /**
     * Example 3: CyclicBarrier - Reusable barrier
     */
    private static void example3_CyclicBarrier() {
        System.out.println("Example 3: CyclicBarrier");
        System.out.println("-----------------------");
        
        CyclicBarrier barrier = new CyclicBarrier(3, () -> {
            System.out.println("All threads reached the barrier!");
        });
        
        for (int i = 0; i < 3; i++) {
            final int threadId = i;
            new Thread(() -> {
                try {
                    System.out.println("Thread " + threadId + " is waiting at barrier");
                    Thread.sleep(1000);
                    barrier.await();
                    System.out.println("Thread " + threadId + " passed the barrier");
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }).start();
        }
        
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println();
    }
    
    /**
     * Example 4: Semaphore - Permit-based access control
     */
    private static void example4_Semaphore() {
        System.out.println("Example 4: Semaphore");
        System.out.println("--------------------");
        
        Semaphore semaphore = new Semaphore(3); // Allow 3 permits
        
        for (int i = 0; i < 5; i++) {
            final int threadId = i;
            new Thread(() -> {
                try {
                    System.out.println("Thread " + threadId + " waiting for permit");
                    semaphore.acquire();
                    System.out.println("Thread " + threadId + " acquired permit");
                    Thread.sleep(2000);
                    System.out.println("Thread " + threadId + " releasing permit");
                    semaphore.release();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }).start();
        }
        
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println();
    }
    
    /**
     * Example 5: Phaser - Flexible barrier
     */
    private static void example5_Phaser() {
        System.out.println("Example 5: Phaser");
        System.out.println("-----------------");
        
        Phaser phaser = new Phaser(3);
        
        for (int i = 0; i < 3; i++) {
            final int threadId = i;
            new Thread(() -> {
                System.out.println("Thread " + threadId + " phase 0");
                phaser.arriveAndAwaitAdvance();
                
                System.out.println("Thread " + threadId + " phase 1");
                phaser.arriveAndAwaitAdvance();
                
                System.out.println("Thread " + threadId + " phase 2");
                phaser.arriveAndDeregister();
            }).start();
        }
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println();
    }
    
    /**
     * Example 6: ForkJoinPool - Divide and conquer
     */
    private static void example6_ForkJoinPool() {
        System.out.println("Example 6: ForkJoinPool");
        System.out.println("-----------------------");
        
        ForkJoinPool pool = new ForkJoinPool();
        
        SumTask task = new SumTask(1, 100);
        long result = pool.invoke(task);
        
        System.out.println("Sum of 1 to 100: " + result);
        
        pool.shutdown();
        System.out.println();
    }
    
    /**
     * Recursive task for ForkJoinPool
     */
    static class SumTask extends RecursiveTask<Long> {
        private final int start;
        private final int end;
        private static final int THRESHOLD = 10;
        
        public SumTask(int start, int end) {
            this.start = start;
            this.end = end;
        }
        
        @Override
        protected Long compute() {
            if (end - start <= THRESHOLD) {
                // Base case: compute directly
                return IntStream.rangeClosed(start, end).sum();
            } else {
                // Divide and conquer
                int mid = (start + end) / 2;
                SumTask left = new SumTask(start, mid);
                SumTask right = new SumTask(mid + 1, end);
                
                left.fork();
                long rightResult = right.compute();
                long leftResult = left.join();
                
                return leftResult + rightResult;
            }
        }
    }
}

