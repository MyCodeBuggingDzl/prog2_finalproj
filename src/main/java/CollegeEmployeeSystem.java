import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;

/**
 * Assignment 3 employee registry. A successful add/remove updates all three
 * collections together. Employee IDs must remain unchanged after registration.
 */
public class CollegeEmployeeSystem {
    private final ArrayList<Employee> employees = new ArrayList<>();
    private final HashSet<Employee> uniqueEmployees = new HashSet<>();
    private final HashMap<String, Employee> employeesById = new HashMap<>();

    public boolean addEmployee(Employee employee) {
        if (employee == null) throw new InvalidEmployeeException("Employee cannot be null.");
        if (employee.getEmployeeId() == null) throw new InvalidEmployeeException("Employee ID cannot be null.");
        if (employee.getEmployeeId().isBlank()) throw new InvalidEmployeeException("Employee ID cannot be blank.");
        String id = employee.getEmployeeId();
        if (employeesById.containsKey(id)) return false;
        if (!uniqueEmployees.add(employee)) return false;
        employees.add(employee);
        employeesById.put(id, employee);
        return true;
    }

    public boolean removeEmployee(String employeeId) {
        if (employeeId == null) return false;
        Employee registered = employeesById.get(employeeId);
        if (registered == null) return false;
        employees.remove(registered);
        uniqueEmployees.remove(registered);
        employeesById.remove(employeeId);
        return true;
    }

    public Employee getEmployeeById(String employeeId) {
        if (employeeId == null) return null;
        return employeesById.get(employeeId);
    }

    public ArrayList<Employee> getEmployees() { return new ArrayList<>(employees); }
    public HashSet<Employee> getUniqueEmployees() { return new HashSet<>(uniqueEmployees); }
    public HashMap<String, Employee> getEmployeesById() { return new HashMap<>(employeesById); }

    public void displayEmployees() {
        for (Employee employee : employees) System.out.println(employee);
    }

    public double calculateTotalPayroll() {
        double total = 0.0;
        for (Employee employee : employees) total += employee.calculatePay();
        return total;
    }

    public ArrayList<Employee> getEmployeesSortedNaturally() {
        ArrayList<Employee> result = getEmployees();
        Collections.sort(result);
        return result;
    }

    public ArrayList<Employee> getEmployeesSortedByPay() {
        ArrayList<Employee> result = getEmployees();
        result.sort(new PayComparator());
        return result;
    }

    public void displayEmployeesRecursive() { displayEmployeesRecursive(0); }

    private void displayEmployeesRecursive(int index) {
        if (index >= employees.size()) return;
        System.out.println(employees.get(index));
        displayEmployeesRecursive(index + 1);
    }

    public double calculateTotalPayrollRecursive() {
        return calculateTotalPayrollRecursive(0);
    }

    private double calculateTotalPayrollRecursive(int index) {
        if (index >= employees.size()) return 0.0;
        return employees.get(index).calculatePay() + calculateTotalPayrollRecursive(index + 1);
    }

    public Employee findEmployeeRecursive(Employee target) {
        if (target == null) return null;
        return findEmployeeRecursive(target, 0);
    }

    private Employee findEmployeeRecursive(Employee target, int index) {
        if (index >= employees.size()) return null;
        if (employees.get(index).equals(target)) return employees.get(index);
        return findEmployeeRecursive(target, index + 1);
    }
}
