package com.example.thread.future;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.List;
import java.util.ArrayList;

/**
 * Callable and Future Examples
 * 
 * Demonstrates:
 * - Callable interface
 * - Future interface
 * - FutureTask
 * - ExecutorService with Callable
 * - Multiple futures
 */
public class CallableFutureExamples {
    
    public static void main(String[] args) {
        System.out.println("=== Callable and Future Examples ===\n");
        
        // Example 1: Callable vs Runnable
        example1_CallableVsRunnable();
        
        // Example 2: Future with Callable
        example2_FutureWithCallable();
        
        // Example 3: FutureTask
        example3_FutureTask();
        
        // Example 4: Multiple Futures
        example4_MultipleFutures();
        
        // Example 5: Future with timeout
        example5_FutureWithTimeout();
        
        // Example 6: InvokeAll with Callables
        example6_InvokeAll();
    }
    
    /**
     * Example 1: Callable vs Runnable
     */
    private static void example1_CallableVsRunnable() {
        System.out.println("Example 1: Callable vs Runnable");
        System.out.println("-------------------------------");
        
        ExecutorService executor = Executors.newSingleThreadExecutor();
        
        // Runnable - doesn't return value
        Runnable runnable = () -> {
            System.out.println("Runnable task executed");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        };
        
        // Callable - returns value
        Callable<String> callable = () -> {
            System.out.println("Callable task executed");
            Thread.sleep(1000);
            return "Result from Callable";
        };
        
        executor.submit(runnable);
        
        Future<String> future = executor.submit(callable);
        
        try {
            String result = future.get();
            System.out.println("Callable result: " + result);
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        executor.shutdown();
        System.out.println();
    }
    
    /**
     * Example 2: Future with Callable
     */
    private static void example2_FutureWithCallable() {
        System.out.println("Example 2: Future with Callable");
        System.out.println("-------------------------------");
        
        ExecutorService executor = Executors.newFixedThreadPool(3);
        
        Callable<Integer> task1 = () -> {
            Thread.sleep(1000);
            return 10;
        };
        
        Callable<Integer> task2 = () -> {
            Thread.sleep(2000);
            return 20;
        };
        
        Callable<Integer> task3 = () -> {
            Thread.sleep(1500);
            return 30;
        };
        
        Future<Integer> future1 = executor.submit(task1);
        Future<Integer> future2 = executor.submit(task2);
        Future<Integer> future3 = executor.submit(task3);
        
        try {
            System.out.println("Future1 result: " + future1.get());
            System.out.println("Future2 result: " + future2.get());
            System.out.println("Future3 result: " + future3.get());
            System.out.println("Total: " + (future1.get() + future2.get() + future3.get()));
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        executor.shutdown();
        System.out.println();
    }
    
    /**
     * Example 3: FutureTask
     */
    private static void example3_FutureTask() {
        System.out.println("Example 3: FutureTask");
        System.out.println("---------------------");
        
        Callable<String> callable = () -> {
            Thread.sleep(1000);
            return "FutureTask result";
        };
        
        FutureTask<String> futureTask = new FutureTask<>(callable);
        
        Thread thread = new Thread(futureTask);
        thread.start();
        
        try {
            String result = futureTask.get();
            System.out.println("FutureTask result: " + result);
        } catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println();
    }
    
    /**
     * Example 4: Multiple Futures
     */
    private static void example4_MultipleFutures() {
        System.out.println("Example 4: Multiple Futures");
        System.out.println("----------------------------");
        
        ExecutorService executor = Executors.newFixedThreadPool(5);
        
        List<Future<Integer>> futures = new ArrayList<>();
        
        for (int i = 0; i < 5; i++) {
            final int taskId = i;
            Callable<Integer> task = () -> {
                Thread.sleep(1000);
                return taskId * 10;
            };
            futures.add(executor.submit(task));
        }
        
        int sum = 0;
        for (Future<Integer> future : futures) {
            try {
                int result = future.get();
                System.out.println("Task result: " + result);
                sum += result;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        
        System.out.println("Total sum: " + sum);
        
        executor.shutdown();
        System.out.println();
    }
    
    /**
     * Example 5: Future with timeout
     */
    private static void example5_FutureWithTimeout() {
        System.out.println("Example 5: Future with Timeout");
        System.out.println("------------------------------");
        
        ExecutorService executor = Executors.newSingleThreadExecutor();
        
        Callable<String> task = () -> {
            Thread.sleep(3000); // Takes 3 seconds
            return "Task completed";
        };
        
        Future<String> future = executor.submit(task);
        
        try {
            // Try to get result with 2 second timeout
            String result = future.get(2, TimeUnit.SECONDS);
            System.out.println("Result: " + result);
        } catch (TimeoutException e) {
            System.out.println("Task timed out!");
            future.cancel(true);
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        executor.shutdown();
        System.out.println();
    }
    
    /**
     * Example 6: InvokeAll with Callables
     */
    private static void example6_InvokeAll() {
        System.out.println("Example 6: InvokeAll with Callables");
        System.out.println("------------------------------------");
        
        ExecutorService executor = Executors.newFixedThreadPool(3);
        
        List<Callable<String>> tasks = new ArrayList<>();
        
        tasks.add(() -> {
            Thread.sleep(1000);
            return "Task1 completed";
        });
        
        tasks.add(() -> {
            Thread.sleep(2000);
            return "Task2 completed";
        });
        
        tasks.add(() -> {
            Thread.sleep(1500);
            return "Task3 completed";
        });
        
        try {
            List<Future<String>> futures = executor.invokeAll(tasks);
            
            for (int i = 0; i < futures.size(); i++) {
                String result = futures.get(i).get();
                System.out.println("Task " + (i + 1) + ": " + result);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        executor.shutdown();
        System.out.println();
    }
}

