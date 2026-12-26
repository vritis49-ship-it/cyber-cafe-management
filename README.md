# Cyber Café Management System

A Java-based management system designed to streamline daily cyber café operations, including workstation sessions, food orders, printing/scanning services, and automated billing. Built using core Object-Oriented Programming (OOP) principles and backed by a UML Class Diagram.

## Key Features
- **Service Management:** Handles multiple café services including computer sessions, food orders, printing jobs, and scanning jobs.
- **Unified Billing Interface:** Uses an `IBillable` interface to standardize cost calculation and billing across different service types.
- **Modular Architecture:** Separates core business logic (`CafeManager`), service models (`CafeService` and subclasses), and user input handling (`In`, `Main`).
- **Type-Safe Service Categorization:** Utilizes a `ServiceType` enum to cleanly manage and classify available services.

## Project Structure
- `Main.java` – Application entry point and user interface flow.
- `CafeManager.java` – Core controller managing active services, records, and operations.
- `CafeService.java` – Base class defining shared attributes and behaviors for café services.
- `IBillable.java` – Interface enforcing consistent billing methods across billable items.
- `ComputerSession.java` – Tracks workstation usage and session duration.
- `FoodOrder.java` – Manages café food and beverage orders.
- `PrintJob.java` & `ScanningJob.java` – Handles document printing and scanning requests.
- `ServiceType.java` – Enum defining supported service categories.
- `In.java` – Utility class for structured console input handling.

## System Design 
![UML Class Diagram](classdiagram.drawio.png)

## Tech Stack & Concepts
- **Language:** Java
- **OOP Concepts:** Interfaces, Inheritance, Polymorphism, Encapsulation, Enums
- **Design:** UML Class Diagrams (Draw.io)

## How to Run
1. Clone the repository:
   ```bash
   git clone [https://github.com/vritis49-ship-it/cyber-cafe-management.git](https://github.com/vritis49-ship-it/cyber-cafe-management.git)
