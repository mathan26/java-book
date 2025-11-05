package com.example.thread.deadlock;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Deadlock Examples
 * 
 * Demonstrates:
 * - Deadlock scenarios
 * - Deadlock detection
 * - Deadlock prevention
 * - Lock ordering
 */
public class DeadlockExample {
    
    public static void main(String[] args) {
        System.out.println("=== Deadlock Examples ===\n");
        
        // Example 1: Deadlock with synchronized blocks
        example1_DeadlockWithSynchronized();
        
        // Example 2: Deadlock with ReentrantLock
        example2_DeadlockWithLock();
        
        // Example 3: Deadlock prevention with lock ordering
        example3_DeadlockPrevention();
        
        // Example 4: Deadlock detection
        example4_DeadlockDetection();
    }
    
    /**
     * Example 1: Deadlock with synchronized blocks
     * WARNING: This will cause a deadlock!
     */
    private static void example1_DeadlockWithSynchronized() {
        System.out.println("Example 1: Deadlock with Synchronized (Will cause deadlock!)");
        System.out.println("------------------------------------------------------------");
        
        Object lock1 = new Object();
        Object lock2 = new Object();
        
        Thread thread1 = new Thread(() -> {
            synchronized (lock1) {
                System.out.println("Thread1 acquired lock1");
                try {
                    Thread.sleep(100); // Simulate some work
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                synchronized (lock2) {
                    System.out.println("Thread1 acquired lock2");
                }
            }
        });
        
        Thread thread2 = new Thread(() -> {
            synchronized (lock2) {
                System.out.println("Thread2 acquired lock2");
                try {
                    Thread.sleep(100); // Simulate some work
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                synchronized (lock1) {
                    System.out.println("Thread2 acquired lock1");
                }
            }
        });
        
        thread1.start();
        thread2.start();
        
        // Wait for threads with timeout
        try {
            thread1.join(2000); // Wait max 2 seconds
            thread2.join(2000);
            
            if (thread1.isAlive() || thread2.isAlive()) {
                System.out.println("DEADLOCK DETECTED! Threads are still alive.");
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println();
    }
    
    /**
     * Example 2: Deadlock with ReentrantLock
     * WARNING: This will cause a deadlock!
     */
    private static void example2_DeadlockWithLock() {
        System.out.println("Example 2: Deadlock with ReentrantLock (Will cause deadlock!)");
        System.out.println("-------------------------------------------------------------");
        
        Lock lock1 = new ReentrantLock();
        Lock lock2 = new ReentrantLock();
        
        Thread thread1 = new Thread(() -> {
            lock1.lock();
            try {
                System.out.println("Thread1 acquired lock1");
                Thread.sleep(100);
                lock2.lock();
                try {
                    System.out.println("Thread1 acquired lock2");
                } finally {
                    lock2.unlock();
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            } finally {
                lock1.unlock();
            }
        });
        
        Thread thread2 = new Thread(() -> {
            lock2.lock();
            try {
                System.out.println("Thread2 acquired lock2");
                Thread.sleep(100);
                lock1.lock();
                try {
                    System.out.println("Thread2 acquired lock1");
                } finally {
                    lock1.unlock();
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            } finally {
                lock2.unlock();
            }
        });
        
        thread1.start();
        thread2.start();
        
        try {
            thread1.join(2000);
            thread2.join(2000);
            
            if (thread1.isAlive() || thread2.isAlive()) {
                System.out.println("DEADLOCK DETECTED! Threads are still alive.");
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println();
    }
    
    /**
     * Example 3: Deadlock prevention with lock ordering
     */
    private static void example3_DeadlockPrevention() {
        System.out.println("Example 3: Deadlock Prevention with Lock Ordering");
        System.out.println("-------------------------------------------------");
        
        Object lock1 = new Object();
        Object lock2 = new Object();
        
        // Both threads acquire locks in the same order
        Thread thread1 = new Thread(() -> {
            synchronized (lock1) { // Acquire lock1 first
                System.out.println("Thread1 acquired lock1");
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                synchronized (lock2) { // Then lock2
                    System.out.println("Thread1 acquired lock2");
                }
            }
            System.out.println("Thread1 completed");
        });
        
        Thread thread2 = new Thread(() -> {
            synchronized (lock1) { // Acquire lock1 first (same order!)
                System.out.println("Thread2 acquired lock1");
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                synchronized (lock2) { // Then lock2 (same order!)
                    System.out.println("Thread2 acquired lock2");
                }
            }
            System.out.println("Thread2 completed");
        });
        
        thread1.start();
        thread2.start();
        
        try {
            thread1.join();
            thread2.join();
            System.out.println("No deadlock! Both threads completed successfully.");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println();
    }
    
    /**
     * Example 4: Deadlock detection using thread dumps
     */
    private static void example4_DeadlockDetection() {
        System.out.println("Example 4: Deadlock Detection");
        System.out.println("-----------------------------");
        
        Object lock1 = new Object();
        Object lock2 = new Object();
        
        Thread thread1 = new Thread(() -> {
            synchronized (lock1) {
                System.out.println("Thread1 acquired lock1");
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                synchronized (lock2) {
                    System.out.println("Thread1 acquired lock2");
                }
            }
        }, "DeadlockThread1");
        
        Thread thread2 = new Thread(() -> {
            synchronized (lock2) {
                System.out.println("Thread2 acquired lock2");
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                synchronized (lock1) {
                    System.out.println("Thread2 acquired lock1");
                }
            }
        }, "DeadlockThread2");
        
        thread1.start();
        thread2.start();
        
        // Monitor for deadlock
        Thread monitor = new Thread(() -> {
            try {
                Thread.sleep(500);
                if (thread1.isAlive() && thread2.isAlive()) {
                    System.out.println("\n=== Deadlock Detection ===");
                    System.out.println("Thread1 state: " + thread1.getState());
                    System.out.println("Thread2 state: " + thread2.getState());
                    System.out.println("Thread1 is alive: " + thread1.isAlive());
                    System.out.println("Thread2 is alive: " + thread2.isAlive());
                    System.out.println("DEADLOCK DETECTED!");
                    System.out.println("To view thread dump, use: jstack <pid>");
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });
        
        monitor.start();
        
        try {
            thread1.join(3000);
            thread2.join(3000);
            monitor.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println();
    }
}

