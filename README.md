# Student System

A small console application to manage students and their course registrations.
Built as a Java lab project during the ITI Open Source Applications Development program.

## Features

- Add a student with a validated name and a unique id
- Register a student in one or more courses with a grade
- Prevent registering the same course twice for the same student
- Print a report for each student showing his courses and grades

## Project structure

- `entity` - `Student` and `Course`
- `interfaces` - `StudentAction`, the actions any student must support
- `database` - in memory storage of the courses and the students
- `utils` - reading and validating the user input
- `app` - `MainSystem`, the menu and the entry point of the program

## Requirements

- Java 21
- Maven

## Run

    mvn clean package
    java -cp target/classes app.MainSystem
