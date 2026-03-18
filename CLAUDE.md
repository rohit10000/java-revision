# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Build System

This is a Gradle-based Java project using the Gradle wrapper.

### Common Commands

Build the project:
```bash
./gradlew build
```

Clean build artifacts:
```bash
./gradlew clean
```

Compile without running tests:
```bash
./gradlew compileJava
```

Run tests:
```bash
./gradlew test
```

Run the application:
```bash
./gradlew run
```

## Project Structure

- **Package namespace**: `org.hertever`
- **Source code**: `src/main/java/org/hertever/`
- **Build output**: `build/` directory

## Dependencies

The project uses:
- **Lombok (1.18.34)**: For annotation-based code generation (@Getter, @Setter, @Data, @EqualsAndHashCode, etc.)
  - Configured as `compileOnly` and `annotationProcessor`
- **JUnit Jupiter (5.10.0)**: For unit testing with JUnit 5

## Code Architecture

This appears to be a Java revision/practice project focused on demonstrating polymorphism concepts:

- **Static Polymorphism (Method Overloading)**: Demonstrated through the `A` interface and `StaticPolymorph` implementation with overloaded `add()` methods
- **Dynamic Polymorphism (Runtime Polymorphism)**: Demonstrated through the `DynamicPolymorph` class hierarchy with `RA` and `RB` subclasses that override the `run()` method

The `Main` class contains demonstration code using pattern matching with `instanceof` for type-specific handling.

All classes are currently defined in a single file (`Main.java`), which is typical for small practice/revision projects but should be refactored into separate files for production code.
