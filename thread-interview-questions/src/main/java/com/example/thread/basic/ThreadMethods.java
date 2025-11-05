package com.example.thread.basic;

/**
 * Thread Methods Examples
 * 
 * Demonstrates important thread methods:
 * - start() - Start a thread
 * - sleep() - Pause thread execution
 * - join() - Wait for thread to complete
 * - yield() - Hint to scheduler to yield
 * - interrupt() - Interrupt a thread
 * - isAlive() - Check if thread is alive
 * - setDaemon() - Set daemon thread
 */
public class ThreadMethods {
    
    public static void main(String[] args) {
        System.out.println("=== Thread Methods Examples ===\n");
        
        // Example 1: sleep() method
        example1_Sleep();
        
        // Example 2: join() method
        example2_Join();
        
        // Example 3: yield() method
        example3_Yield();
        
        // Example 4: interrupt() method
        example4_Interrupt();
        
        // Example 5: isAlive() method
        example5_IsAlive();
        
        // Example 6: Daemon threads
        example6_DaemonThread();
        
        // Example 7: getName() and setName()
        example7_ThreadName();
    }
    
    /**
     * Example 1: sleep() - Pause thread execution
     */
    private static void example1_Sleep() {
        System.out.println("Example 1: sleep() Method");
        System.out.println("-------------------------");
        
        System.out.println("Before sleep");
        try {
            Thread.sleep(1000); // Sleep for 1 second
            System.out.println("After sleep (1 second later)");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println();
    }
    
    /**
     * Example 2: join() - Wait for thread to complete
     */
    private static void example2_Join() {
        System.out.println("Example 2: join() Method");
        System.out.println("------------------------");
        
        Thread thread = new Thread(() -> {
            System.out.println("Thread started");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println("Thread completed");
        });
        
        thread.start();
        System.out.println("Main thread waiting for worker thread...");
        
        try {
            thread.join(); // Wait for thread to complete
            System.out.println("Main thread continues after worker thread completed");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println();
    }
    
    /**
     * Example 3: yield() - Hint scheduler to yield CPU
     */
    private static void example3_Yield() {
        System.out.println("Example 3: yield() Method");
        System.out.println("-------------------------");
        
        Thread thread1 = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                System.out.println("Thread1: " + i);
                Thread.yield(); // Hint to scheduler
            }
        });
        
        Thread thread2 = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                System.out.println("Thread2: " + i);
                Thread.yield(); // Hint to scheduler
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
        System.out.println();
    }
    
    /**
     * Example 4: interrupt() - Interrupt a thread
     */
    private static void example4_Interrupt() {
        System.out.println("Example 4: interrupt() Method");
        System.out.println("-----------------------------");
        
        Thread thread = new Thread(() -> {
            while (!Thread.currentThread().isInterrupted()) {
                System.out.println("Thread is running...");
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    System.out.println("Thread interrupted!");
                    Thread.currentThread().interrupt(); // Restore interrupt status
                    break;
                }
            }
            System.out.println("Thread stopped");
        });
        
        thread.start();
        
        try {
            Thread.sleep(500); // Let thread run for 500ms
            thread.interrupt(); // Interrupt the thread
            thread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println();
    }
    
    /**
     * Example 5: isAlive() - Check if thread is alive
     */
    private static void example5_IsAlive() {
        System.out.println("Example 5: isAlive() Method");
        System.out.println("----------------------------");
        
        Thread thread = new Thread(() -> {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });
        
        System.out.println("Before start - isAlive: " + thread.isAlive());
        
        thread.start();
        System.out.println("After start - isAlive: " + thread.isAlive());
        
        try {
            thread.join();
            System.out.println("After join - isAlive: " + thread.isAlive());
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println();
    }
    
    /**
     * Example 6: Daemon threads - Background threads
     */
    private static void example6_DaemonThread() {
        System.out.println("Example 6: Daemon Thread");
        System.out.println("------------------------");
        
        Thread daemonThread = new Thread(() -> {
            while (true) {
                System.out.println("Daemon thread running...");
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });
        
        daemonThread.setDaemon(true); // Set as daemon thread
        daemonThread.start();
        
        System.out.println("Daemon thread started. Main thread will exit after 2 seconds.");
        try {
            Thread.sleep(2000);
            System.out.println("Main thread exiting. Daemon thread will also terminate.");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println();
    }
    
    /**
     * Example 7: Thread naming
     */
    private static void example7_ThreadName() {
        System.out.println("Example 7: Thread Name");
        System.out.println("----------------------");
        
        Thread thread1 = new Thread(() -> {
            System.out.println("Thread name: " + Thread.currentThread().getName());
        });
        
        Thread thread2 = new Thread(() -> {
            System.out.println("Thread name: " + Thread.currentThread().getName());
        }, "CustomThreadName");
        
        System.out.println("Default thread name: " + thread1.getName());
        thread1.setName("MyThread");
        System.out.println("After setName: " + thread1.getName());
        
        thread1.start();
        thread2.start();
        
        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println();
    }
}

