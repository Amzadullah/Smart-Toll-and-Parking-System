# 🚗 Smart Toll & Parking System

A simple, centralized Smart Toll and Parking Management System developed using **Java 17**, **Spring Boot**, **Spring Data JPA**, **Thymeleaf**, and **H2 Database**.

---

## 🛠️ Technologies Used

* ☕ **Java 17**
* 🌱 **Spring Boot**
* 🗄️ **Spring Data JPA**
* 💾 **H2 Database**
* 🎨 **Thymeleaf**
* 🖥️ **HTML & CSS**
* 🎨 **Bootstrap 5**
* 📦 **Maven**

---

## ✨ Features

### 🚘 Vehicle Management
* Add a new vehicle
* Store vehicle number plate
* Store vehicle type
* Store owner name
* Prevent duplicate vehicle numbers

### 🅿️ Parking Management
* Add parking slots
* View available parking slots
* Park a registered vehicle
* Automatically mark a slot as occupied
* Prevent parking in an occupied slot

### 🚪 Vehicle Exit
* Search active parking record
* Calculate parking duration
* Calculate parking fee
* Store exit time
* Automatically make the parking slot available again

### 💰 Toll Rate Management
* Add vehicle type
* Set toll rate
* Update existing toll rates

### 📋 Records
* View vehicle information
* View parking records
* View entry and exit time
* View parking fee
* View active/completed status

---

## 💵 Parking Fee Calculation

For demonstration purposes, the parking fee logic works as follows:
* **Rate:** Tk 30 per started hour
* **Examples:**
  * 30 minutes → **Tk 30**
  * 60 minutes → **Tk 30**
  * 80 minutes → **Tk 60**
  * 120 minutes → **Tk 60**

The system uses `Math.ceil()` to round up to the nearest started hour.

---

## 🏗️ Project Structure

```text
src
└── main
    ├── java
    │   └── com.example.smartparking
    │       ├── controller
    │       │   └── HomeController.java
    │       ├── entity
    │       │   ├── Vehicle.java
    │       │   ├── ParkingSlot.java
    │       │   ├── ParkingRecord.java
    │       │   └── TollRate.java
    │       ├── repository
    │       │   ├── VehicleRepository.java
    │       │   ├── ParkingSlotRepository.java
    │       │   ├── ParkingRecordRepository.java
    │       │   └── TollRateRepository.java
    │       ├── service
    │       │   └── ParkingService.java
    │       └── SmartTollParkingApplication.java
    └── resources
        ├── templates
        │   └── index.html
        ├── static
        │   └── css
        │       └── style.css
        └── application.properties
Controller: Handles HTTP requests from the user.

Service: Contains the main business logic such as parking allocation and fee calculation.

Repository: Communicates with the database using Spring Data JPA.

Entity: Represents database tables.

💾 Database Configuration
This project uses an embedded H2 File-based Database.

No XAMPP or external MySQL installation required.

Database is automatically created by the application on startup.

Data persists locally in a file database.

JDBC URL: jdbc:h2:file:./data/smartparking

▶️ How to Run
Ensure Java 17 and Maven are installed.

Open the project in your preferred IDE (IntelliJ IDEA, Eclipse, or VS Code).

Allow Maven to download all required dependencies.

Run SmartTollParkingApplication.java.

Open http://localhost:8080 in your web browser.

Add vehicles and parking slots to begin testing.

🗄️ H2 Database Console
Inspect database tables in real-time using the embedded web console:

Console URL: http://localhost:8080/h2-console

JDBC URL: jdbc:h2:file:./data/smartparking

Username: sa

Password: (leave blank)

🔄 Basic Workflow
Plaintext
Add Vehicle ──> Add Parking Slot ──> Park Vehicle ──> Slot Occupied & Record Created
                                                              │
Slot Available <── Record Completed <── Fee Calculated <── Vehicle Exits
🎯 Project Objective
To provide a streamlined, computerized software solution for managing vehicle parking and toll-related activities. It eliminates manual record-keeping errors and simplifies parking slot allocation, vehicle tracking, and fee calculations.

📚 Concepts Demonstrated
Object-Oriented Programming (OOP)

Java 17 & Spring Boot 3

Spring MVC & Layered Architecture

Spring Data JPA & Hibernate

H2 Database Integration

CRUD Operations & Dependency Injection

Server-side Rendering with Thymeleaf & Bootstrap 5

👨‍💻 Project Details
Project Name: Smart Toll & Parking System

Programming Language: Java 17

Framework: Spring Boot

Database: H2 File-based Database

Template Engine: Thymeleaf

Build Tool: Maven

🔮 Future Improvements
User registration & Authentication (Spring Security)

Admin Analytics Dashboard

Online Payment Gateway Integration

QR Code-based Ticket Generation

Automatic License Plate Recognition (ALPR)

Real-time Slot Availability via Hardware Sensors

📄 License
Developed for academic and educational purposes.
