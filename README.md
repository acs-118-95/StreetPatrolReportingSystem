# StreetPatrolReportingSystem

## Introduction
The Street Patrol Defect Vehicle reporting system is a java based application that runs in the console. The idea for this project came from my experience, working as a street patrol employee at Voi, which is an electric scooters and bikes sharing company.
 
This application allows user to report defective vehicles, by entering the vehicle id, defect type, and the location. It also checks for duplicate vehicle ids and saves the report in a text file, which could be accessed later.

## Main Features
- Allows user to report defect vehicles
- Displays list of defects for each vehicle and lets the user select the defect type, also allowing them to enter custom defect.
- Applications checks if the vehicle id is already in the file, and prevents the user from entering same vehicle id twice
- Prevents empty or white space entries for vehicle id, location and custom defect descriptions. Input validation in the menu selection only checks if the number is within the range.
- Saves the report in the form of text file, so that the reports stay safe even when we close the application.
- Allow user to view previously saved reports.

## How to run the application

- Make sure JavaJDK is installed.
- Download or clone the GitHub repository.
- Open the project in IntelliJ IDE or any other Java compatible IDE.
- Open the main.java and run the main method.
- Follow the instructions in the console to create or view defect vehicle reports.

The application saves the report to text file named reports.txt, loads the file everytime the program is restarted.

## Technologies used

- Java SE
- IntelliJ IDE
- Java File I/O
- Git and GitHub