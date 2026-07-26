package com.payroll;

public class Payroll {
    private int id;
    private int employeeId;
    private double basicSalary;
    private double deductions;
    private double netSalary;

    public Payroll(int id, int employeeId, double basicSalary, double deductions, double netSalary) {
        this.id = id;
        this.employeeId = employeeId;
        this.basicSalary = basicSalary;
        this.deductions = deductions;
        this.netSalary = netSalary;
    }

    // Constructor without id (used before insertion) — net salary calculated automatically
    public Payroll(int employeeId, double basicSalary, double deductions) {
        this(-1, employeeId, basicSalary, deductions, basicSalary - deductions);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public double getBasicSalary() {
        return basicSalary;
    }

    public void setBasicSalary(double basicSalary) {
        this.basicSalary = basicSalary;
    }

    public double getDeductions() {
        return deductions;
    }

    public void setDeductions(double deductions) {
        this.deductions = deductions;
    }

    public double getNetSalary() {
        return netSalary;
    }

    public void setNetSalary(double netSalary) {
        this.netSalary = netSalary;
    }

    @Override
    public String toString() {
        return String.format("Payroll ID: %d | Employee ID: %d | Basic: %.2f | Deductions: %.2f | Net: %.2f",
                id, employeeId, basicSalary, deductions, netSalary);
    }
}
