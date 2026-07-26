package com.payroll;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper {

    // Database file will be created automatically in the project's /data folder
    private static final String URL = "jdbc:sqlite:data/payroll.db";

    // Opens and returns a new connection to the SQLite database
    public Connection connect() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    // Creates the employees and payrolls tables if they don't already exist
    public void initializeDatabase() {
        String createEmployees = """
            CREATE TABLE IF NOT EXISTS employees (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                name TEXT NOT NULL,
                department TEXT NOT NULL,
                salary REAL NOT NULL
            );
        """;

        String createPayrolls = """
            CREATE TABLE IF NOT EXISTS payrolls (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                employee_id INTEGER NOT NULL,
                basic_salary REAL NOT NULL,
                deductions REAL NOT NULL,
                net_salary REAL NOT NULL,
                FOREIGN KEY (employee_id) REFERENCES employees(id) ON DELETE CASCADE
            );
        """;

        try (Connection conn = connect();
             Statement stmt = conn.createStatement()) {
            stmt.execute("PRAGMA foreign_keys = ON;");
            stmt.execute(createEmployees);
            stmt.execute(createPayrolls);
        } catch (SQLException e) {
            System.out.println("Error initializing database: " + e.getMessage());
        }
    }

    // ---------- EMPLOYEE CRUD ----------

    public void addEmployee(Employee emp) {
        String sql = "INSERT INTO employees (name, department, salary) VALUES (?, ?, ?)";
        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, emp.getName());
            pstmt.setString(2, emp.getDepartment());
            pstmt.setDouble(3, emp.getSalary());
            pstmt.executeUpdate();
            System.out.println("Employee added successfully.");
        } catch (SQLException e) {
            System.out.println("Error adding employee: " + e.getMessage());
        }
    }

    public List<Employee> getAllEmployees() {
        List<Employee> employees = new ArrayList<>();
        String sql = "SELECT * FROM employees";
        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                employees.add(new Employee(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("department"),
                        rs.getDouble("salary")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error fetching employees: " + e.getMessage());
        }
        return employees;
    }

    public Employee getEmployeeById(int id) {
        String sql = "SELECT * FROM employees WHERE id = ?";
        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return new Employee(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("department"),
                        rs.getDouble("salary")
                );
            }
        } catch (SQLException e) {
            System.out.println("Error fetching employee: " + e.getMessage());
        }
        return null;
    }

    public void updateEmployee(int id, String name, String department, Double salary) {
        StringBuilder sql = new StringBuilder("UPDATE employees SET ");
        List<Object> params = new ArrayList<>();

        if (name != null && !name.isBlank()) {
            sql.append("name = ?, ");
            params.add(name);
        }
        if (department != null && !department.isBlank()) {
            sql.append("department = ?, ");
            params.add(department);
        }
        if (salary != null) {
            sql.append("salary = ?, ");
            params.add(salary);
        }

        if (params.isEmpty()) {
            System.out.println("Nothing to update.");
            return;
        }

        // Remove trailing comma and space
        sql.setLength(sql.length() - 2);
        sql.append(" WHERE id = ?");
        params.add(id);

        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql.toString())) {
            for (int i = 0; i < params.size(); i++) {
                pstmt.setObject(i + 1, params.get(i));
            }
            int rows = pstmt.executeUpdate();
            System.out.println(rows > 0 ? "Employee updated successfully." : "Employee not found.");
        } catch (SQLException e) {
            System.out.println("Error updating employee: " + e.getMessage());
        }
    }

    public void deleteEmployee(int id) {
        String sql = "DELETE FROM employees WHERE id = ?";
        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            int rows = pstmt.executeUpdate();
            System.out.println(rows > 0 ? "Employee deleted successfully." : "Employee not found.");
        } catch (SQLException e) {
            System.out.println("Error deleting employee: " + e.getMessage());
        }
    }

    // ---------- PAYROLL CRUD ----------

    public void addPayroll(Payroll payroll) {
        // Ensure the employee exists before adding a payroll record
        if (getEmployeeById(payroll.getEmployeeId()) == null) {
            System.out.println("Cannot add payroll: Employee ID " + payroll.getEmployeeId() + " does not exist.");
            return;
        }

        String sql = "INSERT INTO payrolls (employee_id, basic_salary, deductions, net_salary) VALUES (?, ?, ?, ?)";
        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, payroll.getEmployeeId());
            pstmt.setDouble(2, payroll.getBasicSalary());
            pstmt.setDouble(3, payroll.getDeductions());
            pstmt.setDouble(4, payroll.getNetSalary());
            pstmt.executeUpdate();
            System.out.println("Payroll record added successfully.");
        } catch (SQLException e) {
            System.out.println("Error adding payroll: " + e.getMessage());
        }
    }

    public List<Payroll> getAllPayrolls() {
        List<Payroll> payrolls = new ArrayList<>();
        String sql = "SELECT * FROM payrolls";
        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                payrolls.add(new Payroll(
                        rs.getInt("id"),
                        rs.getInt("employee_id"),
                        rs.getDouble("basic_salary"),
                        rs.getDouble("deductions"),
                        rs.getDouble("net_salary")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error fetching payrolls: " + e.getMessage());
        }
        return payrolls;
    }

    public void deletePayroll(int id) {
        String sql = "DELETE FROM payrolls WHERE id = ?";
        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            int rows = pstmt.executeUpdate();
            System.out.println(rows > 0 ? "Payroll record deleted successfully." : "Payroll record not found.");
        } catch (SQLException e) {
            System.out.println("Error deleting payroll: " + e.getMessage());
        }
    }
}
