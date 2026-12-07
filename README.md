# Console Calculator (Java)

A menu-driven terminal calculator built with standard Java (`java.util.Scanner`) as **Project 1 of 6** for my Java internship.

## Features
- Supports **Addition (`+`)**, **Subtraction (`-`)**, **Multiplication (`*`)**, and **Division (`/`)** on two numbers.
- Validates user input so non-numeric text doesn't crash the program.
- Handles **division by zero** with a friendly error message.
- Runs in a continuous `while` loop until the user types `exit`.
- Organizes logic into clean, reusable methods (`printMenu()`, `readNumber()`, `add()`, `subtract()`, `multiply()`, `divide()`).

## Requirements
- Java Development Kit (JDK) 8 or higher (tested with OpenJDK / JDK 11+).

## How to Run
1. Clone or download this repository and open a terminal in the project folder.
2. Compile and run the program:
   ```bash
   javac ConsoleCalculator.java
   java ConsoleCalculator
