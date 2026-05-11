# Nursery Console App

## Introduction

Nursery Console App is a simple Java console application developed for the course **Object Oriented Programming Principles Fundamentals (OOPF)**.

This project was created during the final exam as a mini console-based application to demonstrate basic Object-Oriented Programming concepts in Java.

The application simulates a small nursery system where different rooms can contain different plants and sensor/control devices. The project is not a complex real-world system, but it was built to show understanding of Java classes, objects, methods, inheritance, and object relationships.

---

## Project Purpose

The main purpose of this project was to practice and demonstrate OOP concepts such as:

- creating classes and objects
- using constructors
- using methods
- applying inheritance
- working with object relationships
- storing multiple objects inside other objects
- displaying object information using methods such as `toString()` or `displayInfo()`

Before developing the application, a UML diagram was created as a plan for the system structure. This helped organize the classes, attributes, methods, and relationships before writing the code.

---

## Project Concept

The application represents a nursery management system.

In this system:

- rooms can be created
- different plants can be created
- different sensor or controller devices can be created
- plants and devices can be added to rooms
- room and plant information can be displayed in the terminal

The output is shown in the console using print statements and object display methods.

---

## Main Features

### 1. Create Rooms

The application allows creating different nursery rooms.

Each room can have information such as:

- room name
- humidity level
- temperature
- light level

Example:

```java
Room room1 = new Room("Tropical Paradise", 60, 22, "Medium");
Room room2 = new Room("Desert Oasis", 30, 30, "High");
```

---

## 2. Create Plants

The application includes different types of plants, such as:

fruit plants
flower plants

Each plant can have information such as:
- plant name
- scientific name
- water requirement
- sunlight requirement
- moisture level
- description
- season

Example:
```text
Fruit_Plant plant1 = new Fruit_Plant(
    "Mango",
    "Mangifera indica",
    "Moderate",
    "Full Sun",
    5,
    "Tropical fruit with a sweet taste",
    "Summer"
);
```

## 3. Create Sensor and Controller Devices

The application includes different nursery devices, such as:
- sprinkler
- sunlight controller
- temperature controller

These devices are added to rooms to represent basic nursery automation.

Example:
```text
Sprinkler device1 = new Sprinkler("S001", false, 30, 5);
Sun_Light_Controller device3 = new Sun_Light_Controller("L001", false, 30);
Temperature_Controller device4 = new Temperature_Controller("T001", false, 25);
```

## 4. Add Plants and Devices to Rooms

Plants and devices can be added to specific rooms.

Example:
```text
room1.addPlant(plant1);
room1.addDevice(device3);
room1.addDevice(device4);
```

This shows object relationships, where a Room object can contain multiple Plant and Device objects.

---

## 5. Display Information

The application prints information about:
- all rooms
- a specific room
- a specific plant

Example:
```text
roomList.displayInfo();
room1.displayInfo();
plant1.displayInfo();
```

The information is displayed in the terminal using methods such as displayInfo() and toString().

## Technologies Used
- Java
- Object-Oriented Programming
- UML Diagram
- Console / Terminal

## OOP Concepts Used

This project demonstrates several core OOP principles:

### Classes and Objects

Different classes are created for rooms, plants, devices, and room lists.

Objects are then created from these classes.

Example:
```text
Room room1 = new Room("Tropical Paradise", 60, 22, "Medium");
```

---

## Inheritance

Different plant types can inherit common attributes from a general plant class.

For example:
```text
Plant
 ├── Fruit_Plant
 └── Flower_Plant
```
This allows fruit plants and flower plants to share common plant properties while also having their own specific details.

---

## Encapsulation

Class attributes and methods are organized inside classes.

Each class is responsible for managing its own data and behavior.

For example, a Room class manages its own plants, devices, and display information.

---

## Composition

A room can contain multiple plants and devices.

For example:

```text
Room
 ├── Fruit_Plant
 ├── Flower_Plant
 ├── Sprinkler
 ├── Sun_Light_Controller
 └── Temperature_Controller
```

This shows how objects can be connected together inside a program.

---

## Example Program Flow
```text
Create Room_List
      ↓
Create Plants
      ↓
Create Devices
      ↓
Create Rooms
      ↓
Add Plants and Devices to Rooms
      ↓
Add Rooms to Room_List
      ↓
Display Information in Terminal
```

## How to Run the Project
### 1. Clone the Repository
```text 
git clone your-repository-link-here
```
### 2. Open the Project Folder
```text
cd your-project-folder-name
```
### 3. Compile the Java Files
```text
javac *.java
```
### 4. Run the Application
```text
java App
```

## Project Status

This project was created as a final exam project for the Object Oriented Programming Principles Fundamentals course.

It is a simple console-based Java application focused on demonstrating OOP knowledge rather than building a full production system.
