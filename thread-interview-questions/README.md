# Thread Interview Questions - Complete Guide

A comprehensive collection of Java Threading interview questions and coding examples covering beginner to advanced topics.

## 📚 Topics Covered

### 1. Basic Thread Concepts
- Thread creation (extending Thread, implementing Runnable)
- Thread lifecycle (NEW, RUNNABLE, BLOCKED, WAITING, TIMED_WAITING, TERMINATED)
- Thread methods (start, sleep, join, yield, interrupt)
- Daemon threads

### 2. Synchronization
- Synchronized keyword (methods, blocks)
- Intrinsic locks
- Thread safety
- Atomic operations

### 3. Locks and Condition Variables
- ReentrantLock
- ReadWriteLock
- Condition interface
- Lock vs Synchronized

### 4. Thread Pools and ExecutorService
- ThreadPoolExecutor
- FixedThreadPool
- CachedThreadPool
- ScheduledThreadPool
- CompletableFuture

### 5. Producer-Consumer Pattern
- BlockingQueue
- Producer-Consumer implementation
- Wait/Notify mechanism

### 6. Deadlock and Race Conditions
- Deadlock detection and prevention
- Race condition examples
- Thread safety issues

### 7. Concurrent Collections
- ConcurrentHashMap
- CopyOnWriteArrayList
- BlockingQueue implementations
- ConcurrentLinkedQueue

### 8. Callable and Future
- Callable vs Runnable
- Future interface
- ExecutorService with Callable
- FutureTask

### 9. Advanced Topics
- CompletableFuture
- CountDownLatch
- CyclicBarrier
- Semaphore
- Phaser
- ForkJoinPool

## 🚀 How to Run

### Prerequisites
- Java 11 or higher
- Maven 3.6+ (optional, for building)

### Running Examples

#### Option 1: Using Maven
```bash
# Navigate to project directory
cd thread-interview-questions

# Compile the project
mvn compile

# Run specific example
mvn exec:java -Dexec.mainClass="com.example.thread.basic.ThreadCreation"
mvn exec:java -Dexec.mainClass="com.example.thread.synchronization.SynchronizationExamples"
mvn exec:java -Dexec.mainClass="com.example.thread.locks.LockExamples"
mvn exec:java -Dexec.mainClass="com.example.thread.pool.ThreadPoolExamples"
mvn exec:java -Dexec.mainClass="com.example.thread.producerconsumer.ProducerConsumerExample"
mvn exec:java -Dexec.mainClass="com.example.thread.deadlock.DeadlockExample"
mvn exec:java -Dexec.mainClass="com.example.thread.concurrent.CollectionsExamples"
mvn exec:java -Dexec.mainClass="com.example.thread.future.CallableFutureExamples"
mvn exec:java -Dexec.mainClass="com.example.thread.advanced.AdvancedConcurrencyExamples"
```

#### Option 2: Using IDE
1. Open the project in your IDE (IntelliJ IDEA, Eclipse, VS Code)
2. Navigate to the main class
3. Right-click and select "Run"

#### Option 3: Using javac and java
```bash
# Compile all Java files
javac -d target/classes src/main/java/com/example/thread/**/*.java

# Run specific example
java -cp target/classes com.example.thread.basic.ThreadCreation
```

## 🎯 Most Asked Interview Questions

### Beginner Level

#### 1. What is a Thread?
A thread is a lightweight process that can run concurrently with other threads within the same process. It shares the same memory space and resources.

#### 2. Difference between Thread and Process?
- **Process**: Independent execution unit with its own memory space
- **Thread**: Lightweight sub-process that shares memory with other threads in the same process

#### 3. How to create a Thread in Java?
Two ways:
1. **Extend Thread class**: `class MyThread extends Thread { ... }`
2. **Implement Runnable interface**: `class MyTask implements Runnable { ... }`

#### 4. What is the difference between start() and run() methods?
- **start()**: Creates a new thread and calls run() in that thread
- **run()**: Executes in the current thread (no new thread created)

#### 5. What is a Daemon Thread?
A daemon thread is a background thread that doesn't prevent the JVM from exiting when all non-daemon threads finish.

### Intermediate Level

#### 6. What is Synchronization?
Synchronization ensures that only one thread can access a shared resource at a time, preventing race conditions.

#### 7. Difference between Synchronized method and Synchronized block?
- **Synchronized method**: Locks the entire method using the object's intrinsic lock
- **Synchronized block**: Locks only a specific block of code, allowing finer control

#### 8. What is Deadlock?
Deadlock occurs when two or more threads are blocked forever, waiting for each other to release resources.

#### 9. How to prevent Deadlock?
- Avoid nested locks
- Use timeouts with locks
- Lock ordering (acquire locks in the same order)
- Use lock-free data structures

#### 10. What is ThreadPoolExecutor?
ThreadPoolExecutor manages a pool of worker threads, reusing threads to execute multiple tasks efficiently.

### Advanced Level

#### 11. Difference between ReentrantLock and Synchronized?
- **ReentrantLock**: Explicit lock, supports fairness, interruptible, timeout support
- **Synchronized**: Implicit lock, simple to use, automatically released

#### 12. What is Volatile keyword?
Volatile ensures visibility of changes across threads and prevents compiler optimizations. It doesn't provide atomicity.

#### 13. What is Thread Local?
ThreadLocal provides thread-local variables. Each thread has its own copy of the variable.

#### 14. Explain CountDownLatch, CyclicBarrier, and Semaphore
- **CountDownLatch**: One-time synchronization where threads wait for a countdown to reach zero
- **CyclicBarrier**: Reusable barrier where threads wait for each other at a common point
- **Semaphore**: Controls access to a resource with a permit-based system

#### 15. What is CompletableFuture?
CompletableFuture is a powerful class for asynchronous programming, allowing composition of asynchronous operations.

## 💡 Common Coding Problems

1. **Producer-Consumer Problem** - Implement using BlockingQueue
2. **Dining Philosophers Problem** - Classic deadlock scenario
3. **Print numbers in sequence** - Multiple threads printing 1-10 sequentially
4. **Even-Odd Number Printing** - Two threads printing even/odd numbers alternately
5. **Thread-safe Counter** - Implement counter with synchronization
6. **Custom Thread Pool** - Implement your own thread pool
7. **Read-Write Lock Implementation** - Multiple readers, single writer
8. **Thread-safe Singleton** - Double-checked locking pattern
9. **Parallel Array Processing** - Process array elements in parallel
10. **Rate Limiter** - Limit number of requests per second

## 📁 Project Structure

```
thread-interview-questions/
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── example/
│                   └── thread/
│                       ├── basic/
│                       │   ├── ThreadCreation.java
│                       │   ├── ThreadLifecycle.java
│                       │   └── ThreadMethods.java
│                       ├── synchronization/
│                       │   └── SynchronizationExamples.java
│                       ├── locks/
│                       │   └── LockExamples.java
│                       ├── pool/
│                       │   └── ThreadPoolExamples.java
│                       ├── producerconsumer/
│                       │   └── ProducerConsumerExample.java
│                       ├── deadlock/
│                       │   └── DeadlockExample.java
│                       ├── concurrent/
│                       │   └── CollectionsExamples.java
│                       ├── future/
│                       │   └── CallableFutureExamples.java
│                       └── advanced/
│                           └── AdvancedConcurrencyExamples.java
├── pom.xml
└── README.md
```

## 🔧 Key Features

- ✅ Executable examples
- ✅ Clear explanations
- ✅ Sample output
- ✅ Real-world scenarios
- ✅ Interview questions
- ✅ Coding problems
- ✅ Beginner to Advanced
- ✅ Thread safety demonstrations
- ✅ Deadlock detection and prevention

## 📝 Notes

- All examples use Java 11+ features
- Each example can be run independently
- Output is printed to console for easy understanding
- Examples demonstrate both correct and incorrect patterns
- Thread safety best practices included

## 🎓 Learning Path

1. **Start with Basic Thread Creation** - Understand thread fundamentals
2. **Learn Thread Lifecycle** - Understand thread states
3. **Study Synchronization** - Learn thread safety basics
4. **Explore Locks** - Advanced locking mechanisms
5. **Master Thread Pools** - Efficient thread management
6. **Practice Producer-Consumer** - Classic concurrency pattern
7. **Understand Deadlocks** - Problem identification and prevention
8. **Learn Concurrent Collections** - Thread-safe data structures
9. **Advance to Future/Callable** - Asynchronous programming
10. **Master Advanced Topics** - CountDownLatch, CyclicBarrier, etc.

## 🤝 Contributing

Feel free to add more examples or improve existing ones!

## 📄 License

This project is for educational purposes.

