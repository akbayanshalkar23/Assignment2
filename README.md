# Vehicle Management System

## A. Project Overview

The Vehicle Management System is a Java console application developed to demonstrate Object-Oriented Programming (OOP) concepts, particularly inheritance, abstraction, encapsulation, method overriding, and object relationships.

The application manages three types of vehicles: Cars, Motorcycles, and Trucks. Each vehicle has common attributes, including its brand and year, as well as specific attributes depending on its type.

The main purpose of this project is to demonstrate how an abstract superclass can organize shared functionality and how subclasses can provide their own implementations of inherited methods.

The project demonstrates:
- Abstract classes and methods
- Inheritance and constructor chaining
- Method overriding
- Encapsulation
- Protected and package-private access
- Polymorphism using arrays
- Driver–Vehicle associations

## B. Class Hierarchy

### 1. Vehicle (Abstract Superclass)

Vehicle is the abstract parent class of Car, Motorcycle, and Truck.

Fields:
- `brand` — String (protected)
- `year` — int (private)
- `driver` — Driver (private)

Constructor:
- Initializes the brand, year, and driver.
- Validates input values.

Abstract methods:
- `startEngine()`
- `stopEngine()`

Concrete methods:
- `displayInfo()`
- `getDriver()`
- `setDriver()`
- `displayDriverInfo()`

The `getYear()` method uses package-private (default) access.

### 2. Car (Subclass)

Car extends Vehicle.

Additional fields:
- `doors` — int
- `fuelType` — String

Overridden methods:
- `startEngine()`
- `stopEngine()`
- `displayInfo()`

The constructor uses `super()` to initialize the inherited attributes.

### 3. Motorcycle (Subclass)

Motorcycle extends Vehicle.

Additional field:
- `hasSidecar` — boolean

Overridden methods:
- `startEngine()`
- `stopEngine()`
- `displayInfo()`

### 4. Truck (Subclass)

Truck extends Vehicle.

Additional fields:
- `capacity` — double
- `numAxles` — int

Overridden methods:
- `startEngine()`
- `stopEngine()`
- `displayInfo()`

### 5. Driver Class

Driver represents a person assigned to vehicles.

Fields:
- `name` — String
- `licenseNumber` — String

Method:
- `displayDriverInfo()`

### Inheritance and Method Overriding

Car, Motorcycle, and Truck inherit common attributes and functionality from Vehicle using the `extends` keyword.

The `super()` keyword calls the superclass constructor and initializes inherited attributes.

The `@Override` annotation indicates that a subclass provides its own implementation of an inherited method.

Each vehicle type has its own engine-starting and engine-stopping behavior.

### Access Modifiers

The project uses different Java access modifiers:

- `private`: protects fields such as year, driver, doors, fuelType, capacity, and numAxles.
- `protected`: allows subclasses to access the brand field inherited from Vehicle.
- `public`: allows constructors and methods to be accessed from other classes.
- Default (package-private): the `getYear()` method is accessible within the same package but not from unrelated packages.

These access levels demonstrate encapsulation and controlled access to class members.

### Driver–Vehicle Relationship

Each Vehicle stores a reference to a Driver object.

The Main class creates two Driver objects. The same Driver object is assigned to both the Car and Motorcycle, while another Driver is assigned to the Truck.

This demonstrates aggregation and a shared object association.

The assignment describes the Vehicle–Driver relationship using both composition and aggregation. Since sharing the same Driver object is required, this implementation demonstrates the shared aggregation relationship rather than strict exclusive composition.

## C. Instructions to Compile and Run

### Requirements

- Java Development Kit (JDK)
- IntelliJ IDEA or another Java IDE

### Compile

Open the terminal in the project root directory and execute:

```bash
javac -d out src/*.java
```

### Run

```bash
java -cp out Main
```

Alternatively, open the project in IntelliJ IDEA and run `Main.java`.

## D. Screenshots

The following screenshot demonstrates the program output, including:

- Car engine operations and vehicle information.
- Motorcycle engine operations and vehicle information.
- Truck engine operations and vehicle information.
- Driver information for each vehicle.
- Shared Driver association.

### Program Output

![Vehicle Management System Output](docs/screenshots/program-output.png)

## E. Reflection

Inheritance simplified the program design because common attributes and methods were placed in the abstract Vehicle superclass instead of being repeated in every subclass. The Car, Motorcycle, and Truck classes inherit this shared functionality and implement their own engine behavior through method overriding. The `super()` keyword also made constructor chaining possible and helped avoid unnecessary code duplication.

One challenge was understanding the difference between protected, private, and default access modifiers. Protected allows subclasses to access inherited fields, while private restricts access to the declaring class. Default access allows access only within the same package. Another important concept was the relationship between Driver and Vehicle objects. Sharing one Driver object between multiple vehicles demonstrated aggregation and object association. Input validation and null checks also helped make the application safer and more reliable.

## Project Structure

```text
assignment2-vehicle-system/
├── src/
│   ├── Vehicle.java
│   ├── Car.java
│   ├── Motorcycle.java
│   ├── Truck.java
│   ├── Driver.java
│   └── Main.java
├── docs/
│   └── screenshots/
│       └── program-output.png
├── README.md
└── .gitignore
```

## GitHub Branch Strategy

The project uses the following branches:

- `main` — working release.
- `feature/vehicle` — Vehicle superclass and subclasses.
- `feature/driver` — Driver class and object relationships.
- `feature/main` — main program and vehicle array.
- `feature/docs` — README and screenshots.

## UML Diagram

![UML Diagram](docs/uml-diagram.png)  