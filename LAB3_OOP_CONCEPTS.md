# Lab 3 OOP Concepts in Java

This document explains the core Object-Oriented Programming (OOP) ideas used in each exercise of Lab 3.

## Exercise 1: Stack Basics (`StackIntf`, `DequeStack`, `StackTest`)

### OOP concepts used
- **Interface (Abstraction)**  
  `StackIntf<T>` defines *what* a stack should do (`push`, `pop`, `peek`, `isEmpty`, `clear`) without defining *how*.

- **Class Implementation**  
  `DequeStack<T>` is a concrete class that implements the interface behavior.

- **Encapsulation**  
  The internal storage (`ArrayDeque<T>`) is hidden inside `DequeStack`. Other classes use stack methods, not internal data.

- **Generics**  
  `T` allows one reusable stack design for different data types (`String`, `Integer`, etc.).

- **Object Lifecycle and Testing**  
  In JUnit, `@BeforeEach` creates fresh objects before each test, reinforcing isolation between object states.

## Exercise 2: Second Stack Implementation (`ListStack`)

### OOP concepts used
- **Polymorphism via Interface Type**  
  Variables typed as `StackIntf<T>` can reference either `DequeStack<T>` or `ListStack<T>`.

- **Multiple Implementations of One Contract**  
  Both stack classes satisfy the same interface but use different internal data structures (`ArrayDeque` vs `ArrayList`).

- **Substitutability (Liskov-style thinking)**  
  If code depends on `StackIntf`, swapping implementations should not change expected behavior.

- **Low Coupling**  
  Tests and client code depend on the abstraction (`StackIntf`), not one specific class.

## Exercise 3: Exception Handling + New Package (`utilExceptions`)

### OOP concepts used
- **Package as Namespace**  
  `util` and `utilExceptions` can each contain classes named `DequeStack`, `ListStack`, and `StackTest` without conflict.

- **Alternative Interface Contract**  
  `StackIntfWithExceptions<T>` changes behavior expectations: empty `pop`/`peek` now throw `EmptyStackException`.

- **Exception as Object**  
  Java exceptions are objects representing error states. Throwing and catching them is part of robust object behavior.

- **Behavioral Design Choice**  
  Returning `null` and throwing exceptions are two different API design strategies. This exercise compares both contracts.

## Exercise 4: Bracket Parser (`BracketParser`)

### OOP concepts used
- **Composition (Has-a relationship)**  
  `BracketParser` uses a stack object internally instead of inheriting from stack classes.

- **Programming to an Interface**  
  Parser logic uses `StackIntf<Character>` so it can work with any compliant stack implementation.

- **Single Responsibility**  
  Stack classes manage stack operations; `BracketParser` manages bracket-validation logic.

- **Algorithm + OOP Collaboration**  
  The parser algorithm (push opening brackets, pop on closing brackets, validate pairs) is enabled by the stack abstraction.

## Big OOP Takeaways from Lab 3

- Use **interfaces** to define clean contracts.
- Keep internals **encapsulated** behind methods.
- Use **polymorphism** to swap implementations safely.
- Use **packages** to organize responsibilities and avoid naming collisions.
- Use **exceptions** to model invalid states explicitly when needed.
- Combine data structures and classes through **composition** to solve real problems cleanly.
