# Vehicle Management System

##  Project Overview
This project demonstrates the principles of Object-Oriented Programming (OOP): inheritance, abstraction, composition, and aggregation.  
A Vehicle Management System is created with an abstract class `Vehicle` and three subclasses: `Car`, `Motorcycle`, and `Truck`.  
Each vehicle is associated with a driver (`Driver`).

---

## Class Hierarchy
- **Vehicle**
    - Fields: `brand`, `year`, `driver`
    - Methods: `startEngine()`, `stopEngine()` (abstract), `displayInfo()` (concrete)

- **Car (extends Vehicle)**
    - Extra fields: `doors`, `fuelType`
    - Overrides methods `startEngine()`, `stopEngine()`

- **Motorcycle (extends Vehicle)**
    - Extra field: `hasSidecar`
    - Overrides methods `startEngine()`, `stopEngine()`

- **Truck (extends Vehicle)**
    - Extra fields: `capacity`, `numAxles`
    - Overrides methods `startEngine()`, `stopEngine()`

- **Driver**
    - Fields: `name`, `licenseNumber`
    - Method: `displayDriverInfo()`
    - Used in composition (each Vehicle has a Driver) and aggregation (one Driver can be linked to multiple Vehicles).

![img.png](img.png)

