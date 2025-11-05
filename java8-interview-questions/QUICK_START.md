# Quick Start Guide

## Prerequisites
- Java 8 or higher installed
- Maven 3.6+ (optional, for building)

## Quick Start

### Option 1: Using IDE (Recommended)

1. **Open Project in IDE**
   - IntelliJ IDEA: File → Open → Select project folder
   - Eclipse: File → Import → Existing Maven Projects
   - VS Code: Open Folder

2. **Run Examples**
   - Navigate to any main class (e.g., `LambdaExpressions.java`)
   - Right-click → Run 'LambdaExpressions.main()'

### Option 2: Using Command Line

```bash
# Navigate to project directory
cd java8-interview-questions

# Compile all Java files
javac -d target/classes -sourcepath src/main/java src/main/java/com/example/java8/**/*.java

# Run specific example
java -cp target/classes com.example.java8.lambda.LambdaExpressions
java -cp target/classes com.example.java8.streams.StreamsAPI
java -cp target/classes com.example.java8.functional.FunctionalInterfaces
java -cp target/classes com.example.java8.optional.OptionalExamples
java -cp target/classes com.example.java8.datetime.DateTimeAPI
java -cp target/classes com.example.java8.advanced.ParallelStreams
java -cp target/classes com.example.java8.advanced.CompletableFutureExamples
java -cp target/classes com.example.java8.advanced.DefaultMethods
java -cp target/classes com.example.java8.coding.CodingProblems
```

### Option 3: Using Maven

```bash
# Navigate to project directory
cd java8-interview-questions

# Compile project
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

## Learning Path

### Step 1: Start with Basics
1. Run `LambdaExpressions.java` - Understand lambda syntax
2. Run `FunctionalInterfaces.java` - Learn built-in interfaces

### Step 2: Streams API
3. Run `StreamsAPI.java` - Master data processing
4. Practice with `CodingProblems.java` - Apply knowledge

### Step 3: Advanced Features
5. Run `OptionalExamples.java` - Handle null safely
6. Run `DateTimeAPI.java` - Modern date handling
7. Run `ParallelStreams.java` - Performance optimization
8. Run `CompletableFutureExamples.java` - Async programming
9. Run `DefaultMethods.java` - Interface enhancements

## Expected Output

Each example prints:
- Clear section headers
- Example numbers and descriptions
- Code execution results
- Explanatory text

Example output:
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

## Troubleshooting

### Compilation Errors
- Ensure Java 8+ is installed: `java -version`
- Check JAVA_HOME environment variable

### Class Not Found
- Ensure all dependencies are in classpath
- Use `-cp` flag to specify classpath

### Maven Issues
- Run `mvn clean install` first
- Check Maven version: `mvn -version`

## Next Steps

1. Read `INTERVIEW_QUESTIONS.md` for theory
2. Practice each example
3. Modify code to experiment
4. Solve coding problems
5. Review interview questions

## Tips

- **Practice regularly**: Run examples daily
- **Experiment**: Modify code to see different outputs
- **Read documentation**: Understand each feature deeply
- **Solve problems**: Apply knowledge to real scenarios

Happy Learning! 🚀

