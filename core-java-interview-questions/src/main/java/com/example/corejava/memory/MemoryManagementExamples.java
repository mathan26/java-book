package com.example.corejava.memory;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/**
 * Memory Management Examples
 * 
 * Demonstrates Java Memory Management:
 * - Heap and Stack
 * - Garbage Collection
 * - Memory leaks
 * - Finalize method
 * - Weak references
 * - Memory monitoring
 */
public class MemoryManagementExamples {
    
    public static void main(String[] args) {
        System.out.println("=== Memory Management Examples ===\n");
        
        // Example 1: Heap and Stack
        example1_HeapAndStack();
        
        // Example 2: Garbage Collection
        example2_GarbageCollection();
        
        // Example 3: Memory leaks
        example3_MemoryLeaks();
        
        // Example 4: Finalize method
        example4_FinalizeMethod();
        
        // Example 5: Weak references
        example5_WeakReferences();
        
        // Example 6: Memory monitoring
        example6_MemoryMonitoring();
    }
    
    /**
     * Example 1: Heap and Stack
     */
    private static void example1_HeapAndStack() {
        System.out.println("Example 1: Heap and Stack");
        System.out.println("-----------------------");
        
        System.out.println("Stack Memory:");
        System.out.println("- Stores primitive types and method call frames");
        System.out.println("- Fast access, limited size");
        System.out.println("- Automatically managed (LIFO)");
        
        System.out.println("\nHeap Memory:");
        System.out.println("- Stores objects and arrays");
        System.out.println("- Shared by all threads");
        System.out.println("- Managed by Garbage Collector");
        
        // Stack example
        int stackVariable = 10; // Stored in stack
        System.out.println("\nStack variable: " + stackVariable);
        
        // Heap example
        Object heapObject = new Object(); // Stored in heap
        System.out.println("Heap object: " + heapObject);
        
        System.out.println();
    }
    
    /**
     * Example 2: Garbage Collection
     */
    private static void example2_GarbageCollection() {
        System.out.println("Example 2: Garbage Collection");
        System.out.println("---------------------------");
        
        System.out.println("Garbage Collection types:");
        System.out.println("1. Serial GC - Single thread, suitable for small apps");
        System.out.println("2. Parallel GC - Multiple threads, better throughput");
        System.out.println("3. G1 GC - Low latency, large heaps");
        System.out.println("4. ZGC - Ultra-low latency");
        
        // Create objects to be garbage collected
        for (int i = 0; i < 1000; i++) {
            new Object(); // Eligible for GC immediately
        }
        
        // Suggest garbage collection (not guaranteed)
        System.gc();
        
        System.out.println("\nGC suggested. Objects are eligible for collection.");
        
        System.out.println();
    }
    
    /**
     * Example 3: Memory leaks
     */
    private static void example3_MemoryLeaks() {
        System.out.println("Example 3: Memory Leaks");
        System.out.println("---------------------");
        
        System.out.println("Common causes of memory leaks:");
        System.out.println("1. Static collections holding references");
        System.out.println("2. Unclosed resources (Streams, Connections)");
        System.out.println("3. Listener references not removed");
        System.out.println("4. Inner classes holding outer class references");
        
        // Example of potential memory leak
        staticList.add(new LargeObject());
        System.out.println("Added to static list (potential memory leak)");
        System.out.println("Static list size: " + staticList.size());
        
        System.out.println();
    }
    
    /**
     * Example 4: Finalize method
     */
    private static void example4_FinalizeMethod() {
        System.out.println("Example 4: Finalize Method");
        System.out.println("------------------------");
        
        System.out.println("Finalize method:");
        System.out.println("- Called by GC before object is collected");
        System.out.println("- Not guaranteed to be called");
        System.out.println("- Deprecated in Java 9+");
        System.out.println("- Use try-with-resources instead");
        
        FinalizeExample obj = new FinalizeExample("Test");
        obj = null; // Eligible for GC
        
        // Suggest GC
        System.gc();
        
        try {
            Thread.sleep(100); // Give GC time to run
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        System.out.println();
    }
    
    /**
     * Example 5: Weak references
     */
    private static void example5_WeakReferences() {
        System.out.println("Example 5: Weak References");
        System.out.println("------------------------");
        
        Object obj = new Object();
        WeakReference<Object> weakRef = new WeakReference<>(obj);
        
        System.out.println("Weak reference created");
        System.out.println("Object: " + weakRef.get());
        
        // Remove strong reference
        obj = null;
        
        // Suggest GC
        System.gc();
        
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        System.out.println("After GC, weak reference: " + weakRef.get());
        System.out.println("Weak reference is cleared by GC");
        
        System.out.println();
    }
    
    /**
     * Example 6: Memory monitoring
     */
    private static void example6_MemoryMonitoring() {
        System.out.println("Example 6: Memory Monitoring");
        System.out.println("-------------------------");
        
        Runtime runtime = Runtime.getRuntime();
        
        long totalMemory = runtime.totalMemory();
        long freeMemory = runtime.freeMemory();
        long usedMemory = totalMemory - freeMemory;
        long maxMemory = runtime.maxMemory();
        
        System.out.println("Total Memory: " + totalMemory / 1024 / 1024 + " MB");
        System.out.println("Free Memory: " + freeMemory / 1024 / 1024 + " MB");
        System.out.println("Used Memory: " + usedMemory / 1024 / 1024 + " MB");
        System.out.println("Max Memory: " + maxMemory / 1024 / 1024 + " MB");
        
        System.out.println("\nMemory usage: " + 
            (usedMemory * 100 / totalMemory) + "%");
        
        System.out.println();
    }
    
    // ==================== Supporting Classes ====================
    
    /**
     * Static list - potential memory leak
     */
    private static List<LargeObject> staticList = new ArrayList<>();
    
    /**
     * Large object class
     */
    static class LargeObject {
        private byte[] data = new byte[1024 * 1024]; // 1MB
        
        public LargeObject() {
            // Initialize
        }
    }
    
    /**
     * Finalize example class
     */
    static class FinalizeExample {
        private String name;
        
        public FinalizeExample(String name) {
            this.name = name;
        }
        
        @Override
        protected void finalize() throws Throwable {
            System.out.println("Finalize called for: " + name);
            super.finalize();
        }
    }
}

