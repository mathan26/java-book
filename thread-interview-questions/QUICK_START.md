# Thread Interview Questions - Quick Start Guide

## 🚀 Quick Start

### Prerequisites
- Java 11 or higher
- Maven 3.6+ (optional)

### Running Examples

#### Option 1: Using Maven
```bash
cd thread-interview-questions
mvn compile
mvn exec:java -Dexec.mainClass="com.example.thread.basic.ThreadCreation"
```

#### Option 2: Using IDE
1. Open project in IntelliJ IDEA / Eclipse
2. Navigate to any example class
3. Right-click → Run

#### Option 3: Direct Java
```bash
javac -d target/classes src/main/java/com/example/thread/**/*.java
java -cp target/classes com.example.thread.basic.ThreadCreation
```

## 📚 Example Classes

### Basic Thread Concepts
- `ThreadCreation.java` - Different ways to create threads
- `ThreadLifecycle.java` - Thread states and lifecycle
- `ThreadMethods.java` - Thread methods (start, sleep, join, etc.)

### Synchronization
- `SynchronizationExamples.java` - Synchronized keyword, race conditions

### Locks
- `LockExamples.java` - ReentrantLock, ReadWriteLock, Condition

### Thread Pools
- `ThreadPoolExamples.java` - ExecutorService, ThreadPoolExecutor

### Producer-Consumer
- `ProducerConsumerExample.java` - BlockingQueue, wait/notify

### Deadlock
- `DeadlockExample.java` - Deadlock scenarios and prevention

### Concurrent Collections
- `CollectionsExamples.java` - ConcurrentHashMap, CopyOnWriteArrayList

### Future/Callable
- `CallableFutureExamples.java` - Callable, Future, FutureTask

### Advanced Topics
- `AdvancedConcurrencyExamples.java` - CompletableFuture, CountDownLatch, etc.

## 🎯 Learning Path

1. **Start Here**: `ThreadCreation.java`
2. **Understand Lifecycle**: `ThreadLifecycle.java`
3. **Learn Synchronization**: `SynchronizationExamples.java`
4. **Explore Locks**: `LockExamples.java`
5. **Master Thread Pools**: `ThreadPoolExamples.java`
6. **Practice Patterns**: `ProducerConsumerExample.java`
7. **Avoid Deadlocks**: `DeadlockExample.java`
8. **Use Concurrent Collections**: `CollectionsExamples.java`
9. **Advanced Topics**: `AdvancedConcurrencyExamples.java`

## 💡 Tips

- Run examples one by one
- Modify code to understand better
- Check output carefully
- Try breaking examples to see errors
- Experiment with different scenarios

## 📝 Notes

- Some examples may cause deadlocks (intentional for learning)
- Use Ctrl+C to stop if needed
- Output may vary due to thread scheduling
- All examples are standalone and runnable

