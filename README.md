# Vehicle Management System

**Author:** Dilnaz

## A. Project Overview

This project is a Vehicle Management System written in Java. It models different kinds of vehicles and the drivers who operate them.

- **Inheritance:** `Car`, `Motorcycle` and `Truck` extend the abstract class `Vehicle`.
- **Abstraction:** `Vehicle` is abstract. It declares `startEngine()` and `stopEngine()` without a body, and provides the concrete method `displayInfo()`.
- **Composition / Aggregation:** every `Vehicle` holds a `Driver` object. One `Driver` can be assigned to several vehicles.

## B. Class Hierarchy

```
Vehicle (abstract)
├── Car
├── Motorcycle
└── Truck

Driver  <-- used by Vehicle
```

### Superclass and subclasses
- **Vehicle** (abstract): fields `brand`, `year`, `driver`; abstract methods `startEngine()`, `stopEngine()`; concrete method `displayInfo()`.
- **Car**: adds `doors` and `fuelType`.
- **Motorcycle**: adds `hasSidecar`.
- **Truck**: adds `capacity` and `numAxles`.
- **Driver**: has `name` and `licenseNumber`, and the method `displayDriverInfo()`.

### Overridden methods
- `startEngine()` and `stopEngine()` are implemented in every subclass with different messages.
- `displayInfo()` is overridden in each subclass. It calls `super.displayInfo()` first and then prints the subclass fields.

### Access modifiers
- `private`: `brand` and `year` in `Vehicle`, and all fields in the subclasses and `Driver`. They are reached through getters and setters (encapsulation).
- `protected`: `driver` in `Vehicle`, so subclasses can access it directly.
- `public`: constructors and methods.

### Constructor chaining
Each subclass constructor calls `super(brand, year)` to initialize the fields of `Vehicle`.

## C. How to Compile and Run

```
cd src
javac *.java
java Main
```

## D. Screenshots

Program output:

![Program output](docs/screenshots/output.png)

## E. Reflection

Inheritance simplified the design because the common fields (`brand`, `year`) and the method `displayInfo()` are written only once in `Vehicle`, and `Car`, `Motorcycle` and `Truck` reuse them. The abstract class also forces every subclass to implement `startEngine()` and `stopEngine()`.

Method overriding let each vehicle behave in its own way. In `Main`, all vehicles are stored in one `Vehicle[]` array, and the loop calls the same methods, but each object runs its own version.

The main challenge was choosing access modifiers: `brand` and `year` are private (accessed through getters), while `driver` is protected so subclasses can use it. Also, `Vehicle` did not compile until the `Driver` class existed, and I had to add a null check for vehicles without a driver.`.