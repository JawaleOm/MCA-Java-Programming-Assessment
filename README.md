# MCA Java Programming Assessment

## About the Project

This repository contains Java programming practicals, assignments, and exercises prepared as part of **MCA Semester 1 Java Programming** coursework. Each program focuses on core Java concepts ranging from basic input/output and control flow to object-oriented programming, exception handling, file handling, multithreading, generics, collections, and packages.

## Objectives

- Understand Java programming fundamentals.
- Practice object-oriented programming.
- Understand control statements and loops.
- Work with arrays and strings.
- Learn exception handling.
- Understand classes, objects, and methods.
- Practice file handling.
- Understand packages and modular programming.

## Technologies Used

- **Java** (JDK)
- **Object-Oriented Programming (OOP)**
- **Java Standard Library** (`java.util`, `java.io`, `java.lang`)
- **Compatible IDEs / Editors:** VS Code, IntelliJ IDEA, or Eclipse

## Repository Structure

```text
MCA-Java-Programming-Assessment/
├── .gitignore
├── README.md
├── ATMMenu.java
├── ArrayMultiplication.java
├── BankDemo.java
├── CircleArea.java
├── CricketOver.java
├── DistanceDemo.java
├── EmployeeFileManagement.java
├── EvenOdd.java
├── ExceptionDemo.java
├── Factorial.java
├── FindMaximum.java
├── FirstLastDigit.java
├── LargestArrayElement.java
├── LoginDemo.java
├── ManagerSalary.java
├── NumberPattern.java
├── PalindromeString.java
├── PayrollDemo.java
├── PositiveNegativeZero.java
├── StringOccurrence.java
├── Student.java
├── StudentManagement.java
├── Sum.java
├── SwapOverloading.java
└── P12_Satellite/
    ├── P12_Satellite.java
    └── Sun/
        ├── Planet.java
        └── Stars.java
```

## Programs Included

### Basic Java Programs & Conditional Statements
- [`EvenOdd.java`](EvenOdd.java) — Checks whether an entered integer is even or odd.
- [`PositiveNegativeZero.java`](PositiveNegativeZero.java) — Determines whether an integer is positive, negative, or zero.
- [`FirstLastDigit.java`](FirstLastDigit.java) — Extracts and displays the first and last digit of a five-digit number.
- [`ATMMenu.java`](ATMMenu.java) — Menu-driven ATM program using `do-while` and `switch` for checking balance, depositing, and withdrawing money.

### Loops and Number Operations
- [`Factorial.java`](Factorial.java) — Computes the factorial of a number between `0` and `20`.
- [`Sum.java`](Sum.java) — Calculates the sum of digits of an integer.
- [`NumberPattern.java`](NumberPattern.java) — Prints a symmetric numeric pyramid pattern.

### Arrays
- [`ArrayMultiplication.java`](ArrayMultiplication.java) — Reads an integer array and calculates the product of all its elements.
- [`LargestArrayElement.java`](LargestArrayElement.java) — Finds the largest element in an integer array.

### String Operations
- [`PalindromeString.java`](PalindromeString.java) — Checks whether an input string is a palindrome (case-insensitive).

### Classes and Objects
- [`CircleArea.java`](CircleArea.java) — Calculates and displays the area of a circle using class attributes and methods.
- [`DistanceDemo.java`](DistanceDemo.java) — Represents distance in feet and inches and converts it into centimeters.
- [`SwapOverloading.java`](SwapOverloading.java) — Demonstrates method overloading by swapping `int`, `float`, and `char` pairs.

### Inheritance and Polymorphism
- [`ManagerSalary.java`](ManagerSalary.java) — Demonstrates single inheritance where `Manager` extends `Employee` to display total salary with bonus.
- [`PayrollDemo.java`](PayrollDemo.java) — Demonstrates interfaces and runtime polymorphism with `Payroll` implemented by `PermanentEmployee`, `ContractEmployee`, and `PartTimeEmployee`.
- [`Student.java`](Student.java) — Implements the `CalculateResult` interface to compute total marks, percentage, and grade for five subjects.

### Exception Handling
- [`ExceptionDemo.java`](ExceptionDemo.java) — Demonstrates handling `NumberFormatException`, `ArithmeticException`, and `ArrayIndexOutOfBoundsException`.
- [`CricketOver.java`](CricketOver.java) — Uses a custom checked exception (`NoBallException`) while tallying runs in an over.
- [`LoginDemo.java`](LoginDemo.java) — Uses a custom checked exception (`InvalidLoginException`) to validate login credentials.

### File Handling
- [`EmployeeFileManagement.java`](EmployeeFileManagement.java) — Writes employee details to `Employee.txt` using `FileOutputStream` and reads them back with `FileInputStream`.
- [`StringOccurrence.java`](StringOccurrence.java) — Counts occurrences of a search string inside `Myfile.txt` using `BufferedReader`.

### Multithreading, Generics & Collections
- [`BankDemo.java`](BankDemo.java) — Demonstrates multithreading and `synchronized` methods for concurrent bank deposit and withdrawal threads.
- [`FindMaximum.java`](FindMaximum.java) — Demonstrates a generic method (`<T extends Comparable<T>>`) to find the maximum element in `Integer`, `Double`, and `String` arrays.
- [`StudentManagement.java`](StudentManagement.java) — Menu-driven student record management (add, search, update, delete, display) using `ArrayList`.

### Packages
- [`P12_Satellite/`](P12_Satellite/) — Demonstrates creating and importing a custom package (`Sun`):
  - [`P12_Satellite/Sun/Planet.java`](P12_Satellite/Sun/Planet.java) — Defines `Sun.Planet`.
  - [`P12_Satellite/Sun/Stars.java`](P12_Satellite/Sun/Stars.java) — Defines `Sun.Stars`.
  - [`P12_Satellite/P12_Satellite.java`](P12_Satellite/P12_Satellite.java) — Imports `Sun.*` and invokes `Stars` and `Planet`.

## Online Shopping Cart System

- [Online Shopping Cart System](./OnlineShoppingCart/) — A complete Core Java and web-based e-commerce application demonstrating Java OOP principles, shopping cart management, percentage and flat discount strategies, simulated Card/UPI/Cash payment processing, 18% GST order processing, and a responsive web interface powered by Java's HTTP Server API.

## How to Run the Programs

1. **Install JDK:** Ensure Java Development Kit (JDK 8 or higher) is installed and `javac` / `java` are available in your `PATH`.
2. **Clone the repository:**
   ```bash
   git clone https://github.com/JawaleOm/MCA-Java-Programming-Assessment.git
   ```
3. **Open the project folder:**
   ```bash
   cd MCA-Java-Programming-Assessment
   ```
4. **Navigate to the required Java file** (most programs are in the repository root).
5. **Compile the program:**
   ```bash
   javac EvenOdd.java
   ```
6. **Execute the program:**
   ```bash
   java EvenOdd
   ```

> **Note:** Several standalone assignment files define independent classes with the same helper class name in the default package (for example, `Employee` in both `EmployeeFileManagement.java` and `ManagerSalary.java`, and `Student` in both `Student.java` and `StudentManagement.java`). To avoid `.class` file collisions when compiling multiple programs, compile each program into its own output directory:
> ```bash
> javac -d out EvenOdd.java
> java -cp out EvenOdd
> ```
> Also note that `StringOccurrence.java` reads from a file named `Myfile.txt` in the working directory, and `EmployeeFileManagement.java` creates and reads `Employee.txt`.

### Running the Package-Based Program (`P12_Satellite`)

`Planet.java` and `Stars.java` declare `package Sun;`, and `P12_Satellite.java` imports `Sun.*`. Compile and run them from inside the `P12_Satellite` directory:

```bash
cd P12_Satellite
javac Sun/Planet.java Sun/Stars.java P12_Satellite.java
java P12_Satellite
```

## Author

- **GitHub:** [https://github.com/JawaleOm](https://github.com/JawaleOm)

## License

This repository currently has no explicit open-source license.
