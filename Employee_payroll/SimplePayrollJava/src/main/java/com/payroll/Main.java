package com.payroll;

import java.util.List;
import java.util.Scanner;

public class Main {

    private static final DatabaseHelper db = new DatabaseHelper();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        db.initializeDatabase();
        System.out.println("=======================================");
        System.out.println("   Simple Employee Payroll System");
        System.out.println("=======================================");

        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> addEmployee();
                case "2" -> viewAllEmployees();
                case "3" -> updateEmployee();
                case "4" -> deleteEmployee();
                case "5" -> addPayroll();
                case "6" -> viewAllPayrolls();
                case "7" -> deletePayroll();
                case "0" -> {
                    running = false;
                    System.out.println("Exiting. Goodbye!");
                }
                default -> System.out.println("Invalid option, try again.");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n--- MENU ---");
        System.out.println("1. Add Employee");
        System.out.println("2. View All Employees");
        System.out.println("3. Update Employee");
        System.out.println("4. Delete Employee");
        System.out.println("5. Add Payroll Record");
        System.out.println("6. View All Payroll Records");
        System.out.println("7. Delete Payroll Record");
        System.out.println("0. Exit");
        System.out.print("Choose an option: ");
    }

    private static void addEmployee() {
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter department: ");
        String department = scanner.nextLine();
        System.out.print("Enter salary: ");
        double salary = readDouble();

        db.addEmployee(new Employee(name, department, salary));
    }

    private static void viewAllEmployees() {
        List<Employee> employees = db.getAllEmployees();
        if (employees.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }
        System.out.println("\n--- Employees ---");
        for (Employee e : employees) {
            System.out.println(e);
        }
    }

    private static void updateEmployee() {
        System.out.print("Enter Employee ID to update: ");
        int id = readInt();

        if (db.getEmployeeById(id) == null) {
            System.out.println("Employee not found.");
            return;
        }

        System.out.print("New name (leave blank to skip): ");
        String name = scanner.nextLine();
        System.out.print("New department (leave blank to skip): ");
        String department = scanner.nextLine();
        System.out.print("New salary (leave blank to skip): ");
        String salaryInput = scanner.nextLine();

        Double salary = salaryInput.isBlank() ? null : Double.parseDouble(salaryInput);
        db.updateEmployee(id, name, department, salary);
    }

    private static void deleteEmployee() {
        System.out.print("Enter Employee ID to delete: ");
        int id = readInt();
        db.deleteEmployee(id);
    }

    private static void addPayroll() {
        System.out.print("Enter Employee ID: ");
        int empId = readInt();
        System.out.print("Enter basic salary: ");
        double basic = readDouble();
        System.out.print("Enter deductions: ");
        double deductions = readDouble();

        db.addPayroll(new Payroll(empId, basic, deductions));
    }

    private static void viewAllPayrolls() {
        List<Payroll> payrolls = db.getAllPayrolls();
        if (payrolls.isEmpty()) {
            System.out.println("No payroll records found.");
            return;
        }
        System.out.println("\n--- Payroll Records ---");
        for (Payroll p : payrolls) {
            System.out.println(p);
        }
    }

    private static void deletePayroll() {
        System.out.print("Enter Payroll ID to delete: ");
        int id = readInt();
        db.deletePayroll(id);
    }

    // ---------- Helper input methods (basic validation) ----------

    private static int readInt() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }

    private static double readDouble() {
        while (true) {
            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }
}
