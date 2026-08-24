SMART TOLL & PARKING SYSTEM
README.md

🚗 Smart Toll & Parking System
A simple Smart Toll and Parking Management System developed using Java 17, Spring Boot, Spring Data JPA, Thymeleaf, and H2 Database.
🛠️ Technologies Used
    • ☕ Java 17
    • 🌱 Spring Boot
    • 🗄️ Spring Data JPA
    • 💾 H2 Database
    • 🎨 Thymeleaf
    • 🖥️ HTML & CSS
    • 🎨 Bootstrap 5
    • 📦 Maven
✨ Features
🚘 Vehicle Management
    • Add a new vehicle
    • Store vehicle number plate
    • Store vehicle type
    • Store owner name
    • Prevent duplicate vehicle numbers
🅿️ Parking Management
    • Add parking slots
    • View available parking slots
    • Park a registered vehicle
    • Automatically mark a slot as occupied
    • Prevent parking in an occupied slot
🚪 Vehicle Exit
    • Search active parking record
    • Calculate parking duration
    • Calculate parking fee
    • Store exit time
    • Automatically make the parking slot available again
💰 Toll Rate Management
    • Add vehicle type
    • Set toll rate
    • Update existing toll rates
📋 Records
    • View vehicle information
    • View parking records
    • View entry and exit time
    • View parking fee
    • View active/completed status
💵 Parking Fee Calculation
For demonstration purposes, the parking fee is:
Tk 30 per started hour
30 minutes  → Tk 30
60 minutes  → Tk 30
80 minutes  → Tk 60
120 minutes → Tk 60
The system uses Math.ceil() to calculate the started hour.
🏗️ Project Structure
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
🧩 Architecture
User / Browser
       ↓
   Controller
       ↓
     Service
       ↓
   Repository
       ↓
   H2 Database
Controller handles HTTP requests from the user.
Service contains the main business logic such as parking and fee calculation.
Repository communicates with the database using Spring Data JPA.
Entity represents database tables.
💾 Database
This project uses H2 Database instead of MySQL.
    • No XAMPP is required
    • No MySQL installation is required
    • Database is automatically created by the application
    • Data is stored in a local H2 file database
Database URL:
jdbc:h2:file:./data/smartparking
▶️ How to Run
    1. Install Java 17.
    2. Open the project using IntelliJ IDEA, Eclipse or VS Code.
    3. Allow Maven to download the dependencies.
    4. Run SmartTollParkingApplication.java.
    5. Open http://localhost:8080 in a browser.
    6. Add vehicles and parking slots.
    7. Park a registered vehicle.
    8. Exit the vehicle and check the calculated fee.
    9. View the parking/payment records.
🗄️ H2 Database Console
The H2 console is enabled for database inspection.
URL:
http://localhost:8080/h2-console

JDBC URL:
jdbc:h2:file:./data/smartparking

Username:
sa

Password:
leave blank
🔄 Basic Workflow
Add Vehicle
     ↓
Add Parking Slot
     ↓
Park Vehicle
     ↓
Slot becomes Occupied
     ↓
Parking Record Created
     ↓
Vehicle Exits
     ↓
Parking Fee Calculated
     ↓
Record Completed
     ↓
Slot becomes Available
🎯 Project Objective
The main objective of this project is to provide a simple computerized solution for managing vehicle parking and toll-related activities. It reduces manual work and makes parking slot management, vehicle tracking, and fee calculation easier.
📚 Main Concepts Demonstrated
    • Object-Oriented Programming
    • Java 17
    • Spring Boot
    • Spring MVC
    • Layered Architecture
    • Spring Data JPA
    • H2 Database
    • Entity and Repository
    • CRUD Operations
    • Dependency Injection
    • Thymeleaf
    • HTML and CSS
    • Database Integration
    • Basic Business Logic
👨‍💻 Project Information
Project Name: Smart Toll & Parking System
Programming Language: Java 17
Framework: Spring Boot
Database: H2 Database
Template Engine: Thymeleaf
Build Tool: Maven
📌 Academic Project
This project was developed as a simple academic/semester project to demonstrate Java 17, Spring Boot, MVC architecture, JPA, H2 database integration and basic web application development.
🔮 Future Improvements
    • User registration and login
    • Admin dashboard
    • Online payment
    • QR-code-based parking
    • Automatic number-plate recognition
    • Real-time parking availability
    • Email/SMS notifications
    • Role-based access control
    • Advanced reports and analytics
📄 License
This project is created for educational and academic purposes.
