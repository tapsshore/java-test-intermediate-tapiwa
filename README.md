# Java Test - Fluidity Software Solutions

## Refactoring Summary

This project demonstrates a refactoring of the original `Car` class to adhere to SOLID principles.

### Original Issues

The original `Car` class violated multiple SOLID principles:
- Used type codes (0, 1, 2) to represent different vehicle types
- Mixed responsibilities for cars, electric cars, and trucks in one class
- Required modification to add new vehicle types
- Forced all vehicles to implement methods like `fillUpPetrol()` even when inappropriate

### Solution

The refactored code applies all five SOLID principles:

#### 1. Single Responsibility Principle (SRP)
- Separated vehicle types into distinct classes: `Car`, `ElectricCar`, `Truck`
- Each class handles only its specific vehicle type

#### 2. Open/Closed Principle (OCP)
- New vehicle types can be added by extending `Vehicle` without modifying existing code
- Eliminated type codes and conditional logic

#### 3. Liskov Substitution Principle (LSP)
- All vehicle types properly extend `Vehicle` and can be used interchangeably
- Proper inheritance hierarchy ensures substitutability

#### 4. Interface Segregation Principle (ISP)
- Created `Refuelable` interface for petrol-based vehicles
- Created `Maintainable` interface for oil-change capable vehicles
- `ElectricCar` only implements relevant interfaces (not forced to implement `fillUpPetrol()`)

#### 5. Dependency Inversion Principle (DIP)
- Code depends on the `Vehicle` abstraction rather than concrete implementations
- Interfaces define contracts for specific behaviors


### Key Improvements

- Eliminated magic numbers and type codes
- Improved extensibility for new vehicle types
- Better separation of concerns
- Cleaner, more maintainable code structure
- Each vehicle has appropriate cargo capacity constraints

