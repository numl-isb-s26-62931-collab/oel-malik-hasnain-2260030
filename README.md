# OEL - Malik Hasnain (2260030)

Open Ended Lab (OEL) Java tasks covering object-oriented programming, inheritance, interfaces, polymorphism, exception-safe logic, and Java Swing GUI development.

## Tasks

### Task 1 - Rover Movement and Battery

`src/task1/Main.java`

- `Rover` class with ID, name, position `(x, y)`, and battery percentage
- `move(dx, dy)` uses battery equal to the Manhattan distance moved and refuses moves when battery is insufficient
- `charge(amount)` restores battery up to a maximum of 100%
- Creates three rovers, moves them, prints their states, and finds the one farthest from the base

### Task 2 - Employee Salary and Tax

`src/task2/Main.java`

- Abstract `Employee` class with `calculateSalary()`
- `Taxable` interface with `calculateTax()`
- `FullTimeEmployee` (monthly salary, implements `Taxable` with 10% tax)
- `PartTimeEmployee` (hours worked x hourly rate)
- Prints salary and tax for each employee using polymorphism and `instanceof`

### Task 3 - Student Registration Form

`src/task3/StudentRegistrationForm.java`

- Java Swing GUI form with name, roll number, department combo box, gender radio buttons, and terms checkbox
- Validates required fields and terms agreement
- Displays the submitted student details and supports clearing the form

## Project Structure

```text
.
├── .classpath
├── .project
└── src
    ├── task1
    │   └── Main.java
    ├── task2
    │   └── Main.java
    └── task3
        └── StudentRegistrationForm.java
```

This is an Eclipse Java project (`.project` and `.classpath` included), so it can also be imported directly into Eclipse.

## How to Run

Requires Java (JDK 8 or newer). From this directory:

```bash
mkdir -p out
javac -d out $(find src -name "*.java")
```

Then run any task:

```bash
java -cp out task1.Main
java -cp out task2.Main
java -cp out task3.StudentRegistrationForm
```

Task 3 opens a GUI window. Compiled output (`out/`, `bin/`, `*.class`) is ignored by git.
