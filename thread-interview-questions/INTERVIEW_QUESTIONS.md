# Thread Interview Questions - Complete List

## Beginner Level Questions

### 1. What is a Thread?
**Answer:** A thread is a lightweight process that can run concurrently with other threads within the same process. Threads share the same memory space and resources.

**Key Points:**
- Threads are managed by the JVM
- Each thread has its own stack but shares heap memory
- Threads can execute independently

### 2. Difference between Thread and Process?
**Answer:**
- **Process**: Independent execution unit with its own memory space
- **Thread**: Lightweight sub-process that shares memory with other threads in the same process

**Comparison:**
| Process | Thread |
|---------|--------|
| Heavyweight | Lightweight |
| Separate memory space | Shared memory space |
| More overhead | Less overhead |
| Isolated | Can communicate easily |

### 3. How to create a Thread in Java?
**Answer:** Two ways:
1. **Extend Thread class:**
```java
class MyThread extends Thread {
    public void run() {
        // Thread logic
    }
}
MyThread thread = new MyThread();
thread.start();
```

2. **Implement Runnable interface:**
```java
class MyRunnable implements Runnable {
    public void run() {
        // Thread logic
    }
}
Thread thread = new Thread(new MyRunnable());
thread.start();
```

**Best Practice:** Prefer implementing Runnable because:
- Java doesn't support multiple inheritance
- Better separation of concerns
- More flexible

### 4. What is the difference between start() and run() methods?
**Answer:**
- **start()**: Creates a new thread and calls run() in that thread
- **run()**: Executes in the current thread (no new thread created)

**Example:**
```java
Thread thread = new Thread(() -> System.out.println("Running"));
thread.start(); // Creates new thread
thread.run();   // Executes in current thread
```

### 5. What is a Daemon Thread?
**Answer:** A daemon thread is a background thread that doesn't prevent the JVM from exiting when all non-daemon threads finish.

**Key Points:**
- JVM exits when all non-daemon threads complete
- Daemon threads are automatically terminated
- Use for background tasks

**Example:**
```java
Thread daemon = new Thread(() -> {
    while(true) {
        // Background task
    }
});
daemon.setDaemon(true);
daemon.start();
```

### 6. What are the Thread States?
**Answer:** Thread has 6 states:
1. **NEW**: Thread created but not started
2. **RUNNABLE**: Thread is executing or ready to execute
3. **BLOCKED**: Thread waiting for monitor lock
4. **WAITING**: Thread waiting indefinitely
5. **TIMED_WAITING**: Thread waiting with timeout
6. **TERMINATED**: Thread completed execution

### 7. What is Thread Priority?
**Answer:** Thread priority is a hint to the scheduler about which thread should run first. Range: 1 (MIN) to 10 (MAX), default is 5 (NORM).

**Note:** Priority is platform-dependent and not guaranteed.

## Intermediate Level Questions

### 8. What is Synchronization?
**Answer:** Synchronization ensures that only one thread can access a shared resource at a time, preventing race conditions.

**Methods:**
1. **Synchronized keyword** (method or block)
2. **ReentrantLock**
3. **Atomic classes**

### 9. Difference between Synchronized method and Synchronized block?
**Answer:**
- **Synchronized method**: Locks the entire method using the object's intrinsic lock
- **Synchronized block**: Locks only a specific block of code, allowing finer control

**Example:**
```java
// Synchronized method
public synchronized void method() {
    // Entire method is synchronized
}

// Synchronized block
public void method() {
    synchronized(this) {
        // Only this block is synchronized
    }
}
```

### 10. What is Deadlock?
**Answer:** Deadlock occurs when two or more threads are blocked forever, waiting for each other to release resources.

**Conditions for Deadlock:**
1. Mutual exclusion
2. Hold and wait
3. No preemption
4. Circular wait

**Example:**
```java
// Thread1 holds lock1, needs lock2
// Thread2 holds lock2, needs lock1
// Both wait forever = DEADLOCK
```

### 11. How to prevent Deadlock?
**Answer:**
1. **Lock ordering**: Acquire locks in the same order
2. **Lock timeout**: Use tryLock() with timeout
3. **Avoid nested locks**: Minimize lock nesting
4. **Lock-free data structures**: Use concurrent collections

### 12. What is ThreadPoolExecutor?
**Answer:** ThreadPoolExecutor manages a pool of worker threads, reusing threads to execute multiple tasks efficiently.

**Types:**
- **FixedThreadPool**: Fixed number of threads
- **CachedThreadPool**: Creates threads as needed
- **ScheduledThreadPool**: Schedule tasks for execution
- **SingleThreadExecutor**: Single thread execution

### 13. Difference between ReentrantLock and Synchronized?
**Answer:**

| ReentrantLock | Synchronized |
|---------------|--------------|
| Explicit lock | Implicit lock |
| Supports fairness | No fairness option |
| Interruptible | Not interruptible |
| Timeout support | No timeout |
| More flexible | Simpler to use |

### 14. What is Volatile keyword?
**Answer:** Volatile ensures visibility of changes across threads and prevents compiler optimizations. It doesn't provide atomicity.

**Use cases:**
- Simple flags (boolean)
- Read-heavy operations
- Not for compound operations

**Example:**
```java
private volatile boolean flag = true;
```

### 15. What is Thread Local?
**Answer:** ThreadLocal provides thread-local variables. Each thread has its own copy of the variable.

**Use cases:**
- User context in web applications
- Transaction contexts
- Avoiding parameter passing

**Example:**
```java
ThreadLocal<String> threadLocal = ThreadLocal.withInitial(() -> "Default");
threadLocal.set("Value");
String value = threadLocal.get();
```

## Advanced Level Questions

### 16. Explain CountDownLatch, CyclicBarrier, and Semaphore

**CountDownLatch:**
- One-time synchronization
- Counts down from a number to zero
- Threads wait until count reaches zero

**CyclicBarrier:**
- Reusable barrier
- Threads wait at a common point
- All threads must reach barrier before proceeding

**Semaphore:**
- Permit-based access control
- Controls access to a resource
- Can allow multiple permits

### 17. What is CompletableFuture?
**Answer:** CompletableFuture is a powerful class for asynchronous programming, allowing composition of asynchronous operations.

**Features:**
- Non-blocking operations
- Chaining operations
- Combining multiple futures
- Exception handling

**Example:**
```java
CompletableFuture.supplyAsync(() -> 10)
    .thenApply(x -> x * 2)
    .thenAccept(System.out::println);
```

### 18. Difference between Callable and Runnable?
**Answer:**

| Callable | Runnable |
|----------|----------|
| Returns value | No return value |
| Can throw exception | Cannot throw checked exception |
| Used with Future | Used with Thread/ExecutorService |

### 19. What is Producer-Consumer Problem?
**Answer:** A classic synchronization problem where:
- Producer produces items and adds to buffer
- Consumer consumes items from buffer
- Need to coordinate when buffer is full/empty

**Solution:**
- Use BlockingQueue
- Use wait/notify
- Use Condition variables

### 20. What are Concurrent Collections?
**Answer:** Thread-safe collections designed for concurrent access:
- **ConcurrentHashMap**: Thread-safe HashMap
- **CopyOnWriteArrayList**: Thread-safe ArrayList
- **BlockingQueue**: Thread-safe queue
- **ConcurrentLinkedQueue**: Lock-free queue

### 21. Explain ForkJoinPool
**Answer:** ForkJoinPool is designed for divide-and-conquer algorithms using work-stealing.

**Features:**
- Splits tasks recursively
- Workers steal work from other workers
- Efficient for parallel processing

### 22. What is Race Condition?
**Answer:** Race condition occurs when multiple threads access shared data simultaneously and the result depends on the timing of their execution.

**Example:**
```java
// Thread-unsafe counter
int counter = 0;
// Thread1: counter++
// Thread2: counter++
// Result might be 1 instead of 2
```

### 23. How to make a class Thread-safe?
**Answer:**
1. Use synchronized methods/blocks
2. Use ReentrantLock
3. Use volatile for simple flags
4. Use atomic classes (AtomicInteger, etc.)
5. Use concurrent collections
6. Immutable objects

### 24. What is Happens-Before Relationship?
**Answer:** Happens-before is a guarantee that memory writes by one statement are visible to another statement.

**Examples:**
- Synchronized blocks
- Volatile variables
- Thread.start()
- Thread.join()

### 25. Explain Phaser
**Answer:** Phaser is a flexible barrier that supports multiple phases and dynamic registration of parties.

**Features:**
- Multiple phases
- Dynamic party registration
- More flexible than CyclicBarrier

## Coding Problems

### 1. Print numbers 1-10 using 3 threads sequentially
**Solution:** Use synchronization and a shared counter

### 2. Print even and odd numbers alternately
**Solution:** Use wait/notify or Condition variables

### 3. Implement Producer-Consumer
**Solution:** Use BlockingQueue or wait/notify

### 4. Implement Thread-safe Counter
**Solution:** Use synchronized, ReentrantLock, or AtomicInteger

### 5. Implement Custom Thread Pool
**Solution:** Use ThreadPoolExecutor with custom configuration

### 6. Implement Read-Write Lock
**Solution:** Use ReentrantReadWriteLock or implement custom

### 7. Thread-safe Singleton
**Solution:** Double-checked locking or enum singleton

### 8. Parallel Array Processing
**Solution:** Use ForkJoinPool or parallel streams

### 9. Rate Limiter
**Solution:** Use Semaphore or Token Bucket algorithm

### 10. Dining Philosophers Problem
**Solution:** Use Semaphore or lock ordering to prevent deadlock

