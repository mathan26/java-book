# Design Patterns - Java Demo (Maven)

Commonly used patterns with small, runnable examples.

## Patterns Included

- Creational: Singleton, Factory Method, Builder, Prototype
- Structural: Adapter, Decorator, Facade
- Behavioral: Strategy, Observer, Command, Template Method

## Run

```bash
mvn -q -DskipTests exec:java
```

On Windows PowerShell:

```powershell
mvn -q -DskipTests exec:java
```

## Entrypoint

- `com.example.patterns.Application` runs a short demo for each pattern.

