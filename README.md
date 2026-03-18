# Java Revision - Polymorphism Examples

This project contains examples demonstrating core Object-Oriented Programming concepts in Java.

## Concepts Covered

### 1. [Static Polymorphism (Compile-time Polymorphism)](src/main/java/org/hertever/staticpolymorphism)

**Package:** `org.hertever.staticpolymorphism`

Demonstrates method overloading where multiple methods have the same name but different parameters. The method to be called is determined at compile-time based on the method signature.

**Key Classes:**
- `A` - Interface with overloaded `add()` methods
- `StaticPolymorph` - Implementation demonstrating method overloading
- `Main` - Demonstrates static polymorphism in action

**Run:**
```bash
./gradlew run -PmainClass=org.hertever.staticpolymorphism.Main
```

### 2. [Dynamic Polymorphism (Runtime Polymorphism)](src/main/java/org/hertever/dynamicpolymorphism)

**Package:** `org.hertever.dynamicpolymorphism`

Demonstrates method overriding where subclasses provide specific implementations of methods defined in the parent class. The method to be called is determined at runtime based on the actual object type.

**Key Classes:**
- `DynamicPolymorph` - Base class with `run()` method
- `RA` - Subclass overriding `run()` with integer variable
- `RB` - Subclass overriding `run()` with double variable
- `Main` - Demonstrates dynamic polymorphism with pattern matching

**Run:**
```bash
./gradlew run -PmainClass=org.hertever.dynamicpolymorphism.Main
```

## Build & Test

**Build the project:**
```bash
./gradlew build
```

**Clean build artifacts:**
```bash
./gradlew clean
```

**Run tests:**
```bash
./gradlew test
```

## Technologies Used

- Java (with pattern matching for instanceof)
- Gradle
- Lombok (for reducing boilerplate code)
- JUnit 5 (for testing)
