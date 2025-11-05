# Java 8 Interview Questions - Complete Guide

A comprehensive collection of Java 8 features with executable examples covering beginner to advanced topics.

## 📚 Topics Covered

### 1. Lambda Expressions
- Basic syntax and usage
- Anonymous functions
- Collections with lambda
- Comparator with lambda

### 2. Streams API
- Filter, Map, Reduce
- Collect operations
- Sorting and grouping
- Partitioning
- Statistics

### 3. Functional Interfaces
- Predicate
- Function
- Consumer
- Supplier
- BiFunction, BinaryOperator

### 4. Optional
- Creating Optional
- Safe value access
- Default values
- Filter and Map
- Chaining operations

### 5. Date/Time API
- LocalDate, LocalTime, LocalDateTime
- ZonedDateTime
- Period and Duration
- Formatting and Parsing

### 6. Advanced Topics
- Parallel Streams
- CompletableFuture
- Default Methods in Interfaces

### 7. Coding Problems
- Real-world interview questions
- Solutions using Java 8 features

## 🚀 How to Run

### Prerequisites
- Java 8 or higher
- Maven 3.6+ (optional, for building)

### Running Examples

#### Option 1: Using Maven
```bash
# Navigate to project directory
cd java8-interview-questions

# Compile the project
mvn compile

# Run specific example
mvn exec:java -Dexec.mainClass="com.example.java8.lambda.LambdaExpressions"
mvn exec:java -Dexec.mainClass="com.example.java8.streams.StreamsAPI"
mvn exec:java -Dexec.mainClass="com.example.java8.functional.FunctionalInterfaces"
mvn exec:java -Dexec.mainClass="com.example.java8.optional.OptionalExamples"
mvn exec:java -Dexec.mainClass="com.example.java8.datetime.DateTimeAPI"
mvn exec:java -Dexec.mainClass="com.example.java8.advanced.ParallelStreams"
mvn exec:java -Dexec.mainClass="com.example.java8.advanced.CompletableFutureExamples"
mvn exec:java -Dexec.mainClass="com.example.java8.advanced.DefaultMethods"
mvn exec:java -Dexec.mainClass="com.example.java8.coding.CodingProblems"
```

#### Option 2: Using IDE
1. Open the project in your IDE (IntelliJ IDEA, Eclipse, VS Code)
2. Navigate to the main class
3. Right-click and select "Run"

#### Option 3: Using javac and java
```bash
# Compile all Java files
javac -d target/classes src/main/java/com/example/java8/**/*.java

# Run specific example
java -cp target/classes com.example.java8.lambda.LambdaExpressions
java -cp target/classes com.example.java8.streams.StreamsAPI
```

## 📖 Example Output

Each example class includes:
- Clear explanations
- Code examples
- Expected output
- Real-world use cases

### Sample Output Structure

```
=== Lambda Expressions Examples ===

Example 1: Simple Lambda Expression
-----------------------------------
Old way: Hello from anonymous class
New way: Hello from lambda

Example 2: Lambda with Multiple Parameters
------------------------------------------
10 + 5 = 15
10 * 5 = 50
...
```

## 🎯 Interview Questions Covered

### Beginner Level
1. What is a lambda expression?
2. How do you use forEach with collections?
3. What is the difference between map and filter?
4. How do you sort a list using lambda?
5. What is Optional and why use it?

### Intermediate Level
1. Explain the Streams API pipeline
2. What are functional interfaces?
3. How do you group data using streams?
4. Explain the difference between map and flatMap
5. How do you handle null values with Optional?

### Advanced Level
1. When should you use parallel streams?
2. Explain CompletableFuture
3. What are default methods in interfaces?
4. How do you combine multiple CompletableFutures?
5. Explain the difference between Period and Duration

## 💡 Common Coding Problems

1. **Find highest paid employee** - Using max() and Comparator
2. **Group employees by department** - Using groupingBy()
3. **Filter high salary employees** - Using filter() and sorted()
4. **Calculate average salary by department** - Using groupingBy() and averagingDouble()
5. **Find duplicate numbers** - Using frequency() and filter()
6. **Check palindrome** - Using IntStream and allMatch()
7. **Find second highest** - Using sorted() and skip()
8. **Count words** - Using split() and count()
9. **Find longest string** - Using max() and Comparator
10. **Sum of even numbers** - Using filter() and sum()

## 📁 Project Structure

```
java8-interview-questions/
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── example/
│                   └── java8/
│                       ├── lambda/
│                       │   └── LambdaExpressions.java
│                       ├── streams/
│                       │   └── StreamsAPI.java
│                       ├── functional/
│                       │   └── FunctionalInterfaces.java
│                       ├── optional/
│                       │   └── OptionalExamples.java
│                       ├── datetime/
│                       │   └── DateTimeAPI.java
│                       ├── advanced/
│                       │   ├── ParallelStreams.java
│                       │   ├── CompletableFutureExamples.java
│                       │   └── DefaultMethods.java
│                       ├── coding/
│                       │   └── CodingProblems.java
│                       ├── model/
│                       │   └── Employee.java
│                       └── util/
│                           └── EmployeeData.java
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

## 📝 Notes

- All examples use Java 8 features
- Employee data is provided for realistic examples
- Each example can be run independently
- Output is printed to console for easy understanding

## 🎓 Learning Path

1. **Start with Lambda Expressions** - Understand basic syntax
2. **Move to Streams API** - Learn data processing
3. **Study Functional Interfaces** - Understand built-in interfaces
4. **Learn Optional** - Handle null values safely
5. **Explore Date/Time API** - Modern date handling
6. **Advance to Parallel Streams** - Performance optimization
7. **Master CompletableFuture** - Async programming
8. **Practice Coding Problems** - Real interview scenarios

## 🤝 Contributing

Feel free to add more examples or improve existing ones!

## 📄 License

This project is for educational purposes.

