package com.example.thread.locks;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.concurrent.locks.Condition;

/**
 * Lock Examples
 * 
 * Demonstrates different types of locks:
 * - ReentrantLock
 * - ReadWriteLock
 * - Condition variables
 * - Lock vs Synchronized
 */
public class LockExamples {
    
    private static int counter = 0;
    
    public static void main(String[] args) {
        System.out.println("=== Lock Examples ===\n");
        
        // Example 1: ReentrantLock - Basic usage
        example1_ReentrantLock();
        
        // Example 2: ReentrantLock with try-finally
        example2_ReentrantLockWithFinally();
        
        // Example 3: ReadWriteLock - Multiple readers, single writer
        example3_ReadWriteLock();
        
        // Example 4: Condition variables - Wait/Notify with locks
        example4_Condition();
        
        // Example 5: Fair lock
        example5_FairLock();
        
        // Example 6: Lock timeout
        example6_LockTimeout();
    }
    
    /**
     * Example 1: ReentrantLock - Basic usage
     */
    private static void example1_ReentrantLock() {
        System.out.println("Example 1: ReentrantLock - Basic Usage");
        System.out.println("--------------------------------------");
        
        counter = 0;
        Lock lock = new ReentrantLock();
        
        Thread thread1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                lock.lock();
                try {
                    counter++;
                } finally {
                    lock.unlock();
                }
            }
        });
        
        Thread thread2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                lock.lock();
                try {
                    counter++;
                } finally {
                    lock.unlock();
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
        System.out.println("ReentrantLock works correctly!\n");
    }
    
    /**
     * Example 2: ReentrantLock with try-finally (best practice)
     */
    private static void example2_ReentrantLockWithFinally() {
        System.out.println("Example 2: ReentrantLock with try-finally");
        System.out.println("------------------------------------------");
        
        Lock lock = new ReentrantLock();
        
        Thread thread = new Thread(() -> {
            lock.lock();
            try {
                System.out.println("Thread acquired lock");
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            } finally {
                lock.unlock();
                System.out.println("Thread released lock");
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
     * Example 3: ReadWriteLock - Multiple readers, single writer
     */
    private static void example3_ReadWriteLock() {
        System.out.println("Example 3: ReadWriteLock");
        System.out.println("------------------------");
        
        ReadWriteLock readWriteLock = new ReentrantReadWriteLock();
        Lock readLock = readWriteLock.readLock();
        Lock writeLock = readWriteLock.writeLock();
        
        SharedResource resource = new SharedResource();
        
        // Multiple reader threads
        for (int i = 0; i < 3; i++) {
            final int readerId = i;
            Thread reader = new Thread(() -> {
                readLock.lock();
                try {
                    int value = resource.getValue();
                    System.out.println("Reader " + readerId + " read: " + value);
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                } finally {
                    readLock.unlock();
                }
            });
            reader.start();
        }
        
        // Writer thread
        Thread writer = new Thread(() -> {
            writeLock.lock();
            try {
                resource.setValue(100);
                System.out.println("Writer updated value to: " + resource.getValue());
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            } finally {
                writeLock.unlock();
            }
        });
        
        writer.start();
        
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println();
    }
    
    /**
     * Example 4: Condition variables - Wait/Notify with locks
     */
    private static void example4_Condition() {
        System.out.println("Example 4: Condition Variables");
        System.out.println("------------------------------");
        
        Lock lock = new ReentrantLock();
        Condition condition = lock.newCondition();
        
        SharedBuffer buffer = new SharedBuffer();
        
        Thread producer = new Thread(() -> {
            lock.lock();
            try {
                while (buffer.isFull()) {
                    System.out.println("Buffer full, producer waiting...");
                    condition.await();
                }
                buffer.add("Item");
                System.out.println("Producer added item");
                condition.signalAll();
            } catch (InterruptedException e) {
                e.printStackTrace();
            } finally {
                lock.unlock();
            }
        });
        
        Thread consumer = new Thread(() -> {
            lock.lock();
            try {
                while (buffer.isEmpty()) {
                    System.out.println("Buffer empty, consumer waiting...");
                    condition.await();
                }
                String item = buffer.remove();
                System.out.println("Consumer removed: " + item);
                condition.signalAll();
            } catch (InterruptedException e) {
                e.printStackTrace();
            } finally {
                lock.unlock();
            }
        });
        
        producer.start();
        
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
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
     * Example 5: Fair lock - First come, first served
     */
    private static void example5_FairLock() {
        System.out.println("Example 5: Fair Lock");
        System.out.println("--------------------");
        
        Lock fairLock = new ReentrantLock(true); // Fair lock
        
        for (int i = 0; i < 5; i++) {
            final int threadId = i;
            Thread thread = new Thread(() -> {
                fairLock.lock();
                try {
                    System.out.println("Thread " + threadId + " acquired fair lock");
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                } finally {
                    fairLock.unlock();
                }
            });
            thread.start();
        }
        
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println();
    }
    
    /**
     * Example 6: Lock with timeout
     */
    private static void example6_LockTimeout() {
        System.out.println("Example 6: Lock with Timeout");
        System.out.println("----------------------------");
        
        Lock lock = new ReentrantLock();
        
        // Thread 1 holds lock for 2 seconds
        Thread thread1 = new Thread(() -> {
            lock.lock();
            try {
                System.out.println("Thread1 acquired lock");
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            } finally {
                lock.unlock();
                System.out.println("Thread1 released lock");
            }
        });
        
        // Thread 2 tries to acquire lock with timeout
        Thread thread2 = new Thread(() -> {
            try {
                boolean acquired = lock.tryLock(1, java.util.concurrent.TimeUnit.SECONDS);
                if (acquired) {
                    try {
                        System.out.println("Thread2 acquired lock");
                    } finally {
                        lock.unlock();
                    }
                } else {
                    System.out.println("Thread2 could not acquire lock within timeout");
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });
        
        thread1.start();
        
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        thread2.start();
        
        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println();
    }
    
    // Shared resource class
    static class SharedResource {
        private int value = 0;
        
        public int getValue() {
            return value;
        }
        
        public void setValue(int value) {
            this.value = value;
        }
    }
    
    // Shared buffer class
    static class SharedBuffer {
        private java.util.Queue<String> buffer = new java.util.LinkedList<>();
        private static final int MAX_SIZE = 5;
        
        public boolean isFull() {
            return buffer.size() >= MAX_SIZE;
        }
        
        public boolean isEmpty() {
            return buffer.isEmpty();
        }
        
        public void add(String item) {
            buffer.add(item);
        }
        
        public String remove() {
            return buffer.poll();
        }
    }
}

