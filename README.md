# 🚛 Eco-Fleet Manager: Comprehensive Java OOP Project

## 📌 Project Purpose
The **Eco-Fleet Manager** is a package-structured console application designed to simulate a modern vehicle fleet management platform (similar to logistics or ridesharing systems). This project is purposefully engineered to demonstrate mastery of all 11 core Object-Oriented Programming (OOP) principles and robust Java application design foundations learned at BITS College.

---

## 🛠️ Mapping Core Topics to Implementation

This project implements every mandatory grading criterion cleanly and transparently:

### 1. 📌 Packages
The codebase is organized into modular packages to mimic industry-standard design patterns:
* `com.fleet.models`: Houses the core data structures and entity blueprints (`Vehicle`, `ElectricCar`).
* `com.fleet.app`: Contains the execution layer and user interaction logic (`FleetApp`).

### 2. 📌 Abstraction
* **Implementation:** `public abstract class Vehicle`
* **Purpose:** A generic "Vehicle" cannot exist on its own; it serves strictly as a conceptual contract. It defines an abstract operational method `public abstract void fuelUp();` which forces concrete sub-classes to declare their own refueling mechanism.

### 3. 📌 Inheritance using `extends`
* **Implementation:** `public class ElectricCar extends Vehicle`
* **Purpose:** Establishes a formal **IS-A relationship** (an Electric Car *is a* Vehicle), automatically inheriting core structural states and operational logic without redundant code rewriting.

### 4. 📌 Access Modifiers
We implement strict level-appropriate visibility access across members:
* `private`: Restricted exclusively to the declaring class (e.g., `private String plateNumber`).
* `protected`: Exposed to the family tree, allowing subclasses to read/write directly (e.g., `protected String model`).
* `public`: Fully open to all external packages and execution domains.

### 5. 📌 Encapsulation
* **Implementation:** `private String plateNumber;` managed via `public String getPlateNumber()` and set through dedicated entry fields.
* **Purpose:** Protects critical structural data from external exposure or malicious/accidental outside manipulation.

### 6. 📌 Constructors & Chaining
* **Implementation:** The parent `Vehicle` initializes core properties. The child `ElectricCar` invokes `super(plateNumber, model);` as its very first statement, ensuring parent initialization protocols complete successfully before evaluating child parameters.

### 7. 📌 Method Overriding
* **Implementation:** Subclasses redefine structural methods using the `@Override` annotation:
  * `fuelUp()`: Overrides to charge a high-capacity battery cell rather than pump combustible gasoline.
  * `displayInfo()`: Overrides to append subclass-specific states (Battery Level %) alongside parent metrics.

### 8. 📌 Polymorphism & Dynamic Method Dispatch
* **Implementation:** Storing objects inside a generalized container: `Vehicle myCar = new ElectricCar(...);`
* **Purpose:** During iteration, invoking `v.fuelUp()` triggers the overridden subclass version automatically at runtime, showcasing Java's dynamic type binding capabilities.

### 9. 📌 Dynamically Sized Collections (`ArrayList`)
* **Implementation:** `ArrayList<Vehicle> myFleet = new ArrayList<>();`
* **Purpose:** Standard native arrays have static size limitations. An `ArrayList` accommodates a dynamic, continuously scaling workforce environment.

### 10. 📌 User Input via `Scanner`
* **Implementation:** Utilizing `Scanner input = new Scanner(System.in);` to interactively ingest character metrics, operational strings, and inventory targets directly from the operator terminal.

### 11. 📌 Robust Exception Handling (`try-catch`)
* **Implementation:** Wrapping execution scopes inside a guarded `try {} catch (Exception e) {} finally {}` construct.
* **Purpose:** Intercepts format mismatches or erroneous input flows gracefully, keeping the terminal running safely instead of allowing a catastrophic application crash.

---

## 📂 Directory & File Structure

```text
src/
 Vehicle.java       (Abstract Parent Class)
 ElectricCar.java   (Concrete Subclass)
 FleetApp.java      (Main Entry & Controller)