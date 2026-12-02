import java.util.Objects;

/**
 * Abstract root of the college employee hierarchy.
 * Employee ID is the immutable identity of an employee.
 * Natural ordering: employee ID ascending.
 */
public abstract class Employee implements Comparable<Employee> {
    private final String employeeId;
    private String name;
    private double baseSalary;

    public Employee() {
        this("UNASSIGNED", "Unnamed Employee", 0.0);
    }

    public Employee(String employeeId, String name, double baseSalary) {
        if (employeeId == null || employeeId.isBlank()) {
            throw new IllegalArgumentException("Employee ID cannot be blank.");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Employee name cannot be blank.");
        }
        if (baseSalary < 0 || Double.isNaN(baseSalary) || Double.isInfinite(baseSalary)) {
            throw new IllegalArgumentException("Base salary must be a finite non-negative value.");
        }
        this.employeeId = employeeId.trim();
        this.name = name.trim();
        this.baseSalary = baseSalary;
    }

    public Employee(Employee other) {
        this(requireOther(other).employeeId, other.name, other.baseSalary);
    }

    private static Employee requireOther(Employee other) {
        if (other == null) throw new IllegalArgumentException("Source employee cannot be null.");
        return other;
    }

    public abstract double calculatePay();

    public String getEmployeeId() { return employeeId; }
    public String getName() { return name; }
    public double getBaseSalary() { return baseSalary; }

    // Employee ID is deliberately immutable because it defines object identity.
    public void setName(String name) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Name cannot be blank.");
        this.name = name.trim();
    }

    public void setBaseSalary(double baseSalary) {
        if (baseSalary < 0 || Double.isNaN(baseSalary) || Double.isInfinite(baseSalary)) {
            throw new IllegalArgumentException("Base salary must be finite and non-negative.");
        }
        this.baseSalary = baseSalary;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Employee)) return false;
        Employee other = (Employee) obj;
        return Objects.equals(employeeId, other.employeeId);
    }

    @Override
    public final int hashCode() {
        return Objects.hash(employeeId);
    }

    @Override
    public int compareTo(Employee other) {
        if (other == null) throw new NullPointerException("Cannot compare an employee to null.");
        return employeeId.compareTo(other.employeeId);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + " | ID: " + employeeId
                + " | Name: " + name + " | Base salary: "
                + String.format("$%.2f", baseSalary);
    }
}
