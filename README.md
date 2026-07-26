# Simple Employee Payroll System (Plain Java + JDBC + SQLite)

A console-based Employee Payroll Management System built with **plain Java** (no Spring/framework),
using **JDBC** for database access and **SQLite** for storage. Built to strengthen core Java
fundamentals: OOP, exception handling, and direct SQL database interaction.

## Features
- Add / View / Update / Delete Employees
- Add / View / Delete Payroll records (auto-calculates net salary)
- Data persists in a local SQLite file (`data/payroll.db`) — no external DB server needed
- Foreign key link between payroll records and employees (cascade delete)

## Tech Stack
- Java 17
- JDBC (java.sql)
- SQLite (via `sqlite-jdbc` driver)
- Maven (for dependency management & building)

## Project Structure
```
SimplePayrollJava/
├── pom.xml
├── data/                       ← SQLite database file auto-created here
└── src/main/java/com/payroll/
    ├── Employee.java           ← Employee model
    ├── Payroll.java            ← Payroll model
    ├── DatabaseHelper.java     ← All JDBC/SQL logic (CRUD)
    └── Main.java                ← Console menu / entry point
```

## How to Run (VS Code)

1. **Prerequisites**: Install the "Extension Pack for Java" in VS Code, and make sure Java 17+ and Maven are installed.
   ```
   java -version
   mvn -version
   ```

2. **Open the folder** `SimplePayrollJava` in VS Code.

3. **Build the project** (downloads the SQLite driver automatically):
   ```
   mvn clean install
   ```

4. **Run it** — either:
   - Click the ▶️ Run button above `public static void main` in `Main.java`, **or**
   - Run from terminal:
     ```
     mvn compile exec:java -Dexec.mainClass="com.payroll.Main"
     ```

5. On first run, it automatically creates `data/payroll.db` and the required tables — no manual DB setup needed.

## How to Build a Standalone JAR (for submission/sharing)
```
mvn clean package
java -jar target/SimplePayrollJava.jar
```
This produces one runnable `.jar` file with everything bundled in — anyone with Java installed can run it directly.

## Example Usage
```
1. Add Employee → enter name, department, salary
2. View All Employees → lists all stored employees
5. Add Payroll Record → enter Employee ID, basic salary, deductions
   → net salary is calculated automatically (basic - deductions)
```

## Notes
- All SQL queries are written manually using JDBC's `PreparedStatement` (no ORM/framework auto-generation).
- Basic input validation and try-catch error handling included around all database operations.
