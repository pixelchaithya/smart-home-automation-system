# smart-home-automation-system

A Java-based Smart Home Automation System that simulates the control and management of household devices through an interactive console application.

The project demonstrates core Object-Oriented Programming (OOP) principles, including abstraction, encapsulation, inheritance, polymorphism, and interfaces, through a modular and extensible software design.

## Overview

The Smart Home Automation System provides a centralized interface for managing multiple smart devices within a virtual home environment.

Users can switch devices on or off, adjust device-specific settings, and monitor their current operational status.

This project is developed as a Java OOP application and focuses on software-based device simulation rather than physical IoT hardware integration.

## Features

- **Device Management:** Manage multiple smart devices from a centralized interface.
- **Power Control:** Turn supported devices ON or OFF.
- **Brightness Control:** Adjust light brightness from 0% to 100%.
- **Fan Speed Control:** Configure fan speed across five levels.
- **Temperature Control:** Set air conditioner temperature between 16°C and 30°C.
- **Security Monitoring:** Activate or deactivate the simulated security system.
- **Device Status Monitoring:** View the current status and settings of all registered devices.
- **Input Validation:** Validate user inputs and device-specific configuration ranges.

## Devices Supported

| Device | Available Operations |
|---|---|
| Smart Light | Power control, brightness adjustment |
| Smart Fan | Power control, speed adjustment |
| Air Conditioner | Power control, temperature adjustment |
| Security System | Activate/deactivate monitoring |

## Technology Stack

- **Programming Language:** Java
- **Development Environment:** Visual Studio Code
- **Version Control:** Git and GitHub
- **Application Type:** Console-based application

## Object-Oriented Programming Concepts

The application incorporates the following OOP concepts:

| Concept | Implementation |
|---|---|
| Abstraction | Abstract `SmartDevice` class |
| Encapsulation | Private device-specific attributes |
| Inheritance | Device classes extend `SmartDevice` |
| Polymorphism | Overridden device methods and runtime method dispatch |
| Interfaces | `Switchable` and `Adjustable` interfaces |
| Method Overriding | Device-specific implementations of common methods |

## Project Structure

```text
smart-home-automation-system/
│
├── src/
│   ├── Switchable.java
│   ├── Adjustable.java
│   ├── SmartDevice.java
│   ├── Light.java
│   ├── Fan.java
│   ├── AirConditioner.java
│   ├── SecuritySystem.java
│   ├── SmartHomeManager.java
│   └── Main.java
│
├── .gitignore
└── README.md
```

## Getting Started

### Prerequisites

- Java Development Kit (JDK 17 or later)
- Visual Studio Code or any Java-compatible IDE
- Git (for version control)

### Installation

1. Clone the repository:

```bash
git clone <repository-url>
```

2. Navigate into the project directory:

```bash
cd smart-home-automation-system
```

3. Navigate to the source directory:

```bash
cd src
```

### Compile the Application

```bash
javac *.java
```

### Run the Application

```bash
java Main
```

## Application Workflow

1. Launch the application.
2. View the list of available smart devices.
3. Select a device using its device ID.
4. Perform operations such as switching the device ON/OFF or adjusting its settings.
5. View the updated device status.
6. Exit the application when finished.

## Team Collaboration

This project is collaboratively developed by a team of four members using Git and GitHub.

Each member contributes to a designated module of the application. Individual development branches and commits are used to support collaborative development and version control.

## Scope and Limitations

This implementation is a software-based simulation of a smart home environment. Device operations update their virtual states within the application.

Physical appliance control, IoT hardware integration, and real-time sensor communication are outside the scope of the current implementation.

## Future Enhancements

- Graphical user interface (GUI).
- Room-wise device organization.
- Dynamic device registration and removal.
- Energy consumption monitoring.
- Scheduling and automated device control.
- IoT integration for physical device operation.

---

**Academic Project | Java Object-Oriented Programming**
