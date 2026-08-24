# SmartPark — Smart Toll & Parking (Spring Boot + H2)

Simple intermediate-level Spring Boot project for a Smart Toll and Parking System.

## Features
- H2 embedded database — no MySQL setup needed.
- No predefined/fake vehicles. A vehicle is saved when it first enters.
- Automatic parking-slot allocation.
- Main Vehicle List shows only vehicles currently inside.
- Clicking an active vehicle takes the user to its occupied parking slot.
- Clicking an occupied slot opens automatic exit.
- Parking fee is calculated automatically on exit.
- Toll rates are editable from the dashboard and automatically used for new entries.
- Known vehicles can be selected again from the entry popup after they have exited.
- Parking, toll and activity records are stored in H2.

## Run
1. Open the project in VS Code/Eclipse/IntelliJ.
2. Run `SmartTollParkingApplication.java`.
3. Open `http://localhost:8080`.

Java 17+ is suitable. H2 creates/updates the database automatically.
