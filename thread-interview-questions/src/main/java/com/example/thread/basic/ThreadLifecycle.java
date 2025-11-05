package com.example.thread.basic;

/**
 * Thread Lifecycle Examples
 * 
 * Demonstrates different thread states:
 * - NEW
 * - RUNNABLE
 * - BLOCKED
 * - WAITING
 * - TIMED_WAITING
 * - TERMINATED
 */
public class ThreadLifecycle {
    
    public static void main(String[] args) {
        System.out.println("=== Thread Lifecycle Examples ===\n");
        
        // Example 1: NEW state
        example1_NewState();
        
        // Example 2: RUNNABLE state
        example2_RunnableState();
        
        // Example 3: TIMED_WAITING state
        example3_TimedWaitingState();
        
        // Example 4: BLOCKED state
        example4_BlockedState();
        
        // Example 5: WAITING state
        example5_WaitingState();
        
        // Example 6: TERMINATED state
        example6_TerminatedState();
    }
    
    /**
     * Example 1: NEW state - Thread created but not started
     */
    private static void example1_NewState() {
        System.out.println("Example 1: NEW State");
        System.out.println("--------------------");
        
        Thread thread = new Thread(() -> {
            System.out.println("Thread is running");
        });
        
        System.out.println("Thread state: " + thread.getState()); // NEW
        System.out.println();
    }
    
    /**
     * Example 2: RUNNABLE state - Thread is executing
     */
    private static void example2_RunnableState() {
        System.out.println("Example 2: RUNNABLE State");
        System.out.println("-------------------------");
        
        Thread thread = new Thread(() -> {
            System.out.println("Thread is running");
        });
        
        thread.start();
        
        // Check state while running (might be RUNNABLE or TERMINATED)
        System.out.println("Thread state after start: " + thread.getState());
        
        try {
            thread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println();
    }
    
    /**
     * Example 3: TIMED_WAITING state - Thread waiting with timeout
     */
    private static void example3_TimedWaitingState() {
        System.out.println("Example 3: TIMED_WAITING State");
        System.out.println("------------------------------");
        
        Thread thread = new Thread(() -> {
            try {
                Thread.sleep(2000); // Thread enters TIMED_WAITING state
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });
        
        thread.start();
        
        try {
            Thread.sleep(100); // Give thread time to enter TIMED_WAITING
            System.out.println("Thread state during sleep: " + thread.getState()); // TIMED_WAITING
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        try {
            thread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println();
    }
    
    /**
     * Example 4: BLOCKED state - Thread waiting for monitor lock
     */
    private static void example4_BlockedState() {
        System.out.println("Example 4: BLOCKED State");
        System.out.println("------------------------");
        
        Object lock = new Object();
        
        Thread thread1 = new Thread(() -> {
            synchronized (lock) {
                try {
                    Thread.sleep(2000); // Hold lock for 2 seconds
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });
        
        Thread thread2 = new Thread(() -> {
            synchronized (lock) {
                System.out.println("Thread2 acquired lock");
            }
        });
        
        thread1.start();
        thread2.start();
        
        try {
            Thread.sleep(100); // Give thread2 time to try acquiring lock
            System.out.println("Thread2 state (waiting for lock): " + thread2.getState()); // BLOCKED
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println();
    }
    
    /**
     * Example 5: WAITING state - Thread waiting indefinitely
     */
    private static void example5_WaitingState() {
        System.out.println("Example 5: WAITING State");
        System.out.println("-----------------------");
        
        Object lock = new Object();
        
        Thread thread = new Thread(() -> {
            synchronized (lock) {
                try {
                    lock.wait(); // Thread enters WAITING state
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });
        
        thread.start();
        
        try {
            Thread.sleep(100); // Give thread time to enter WAITING
            System.out.println("Thread state (waiting on lock): " + thread.getState()); // WAITING
            
            // Notify to wake up the thread
            synchronized (lock) {
                lock.notify();
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        try {
            thread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println();
    }
    
    /**
     * Example 6: TERMINATED state - Thread completed execution
     */
    private static void example6_TerminatedState() {
        System.out.println("Example 6: TERMINATED State");
        System.out.println("--------------------------");
        
        Thread thread = new Thread(() -> {
            System.out.println("Thread completed execution");
        });
        
        thread.start();
        
        try {
            thread.join(); // Wait for thread to complete
            System.out.println("Thread state after completion: " + thread.getState()); // TERMINATED
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println();
    }
}

