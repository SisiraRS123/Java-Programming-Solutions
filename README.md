# Student Management System (Core Java)

A menu-driven console application for managing student records.

## Features
- Add, display, search, update and delete student records
- Prevent duplicate student IDs
- Validate student details and marks (0–100)

## Concepts
Classes, objects, encapsulation, constructors, getters/setters, ArrayList,
loops, methods, conditionals and exception handling.

## Project structure
- `src/Main.java` – menu and user interaction
- `src/Student.java` – student data model
- `src/StudentManager.java` – record management operations

## Run
Requires JDK 8 or later. From the project folder:

```bash
javac src/*.java
java -cp src Main
```

## Note
This version stores records in memory only; records are cleared when the program exits.
Please run, understand and customize the project before submitting it as your own work.
