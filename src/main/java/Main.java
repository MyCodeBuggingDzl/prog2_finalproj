import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        CollegeEmployeeSystem system = new CollegeEmployeeSystem();

        Employee[] samples = {
                new DepartmentManager("E101", "Amina Rahman", "CST", 95000, 0.08, 12),
                new ProjectManager("E102", "Daniel Wong", "CST", 95000, 0.06, "AI Lab"),
                new FullTimeFaculty("E103", "Priya Shah", "CST", 82000, 1800),
                new PartTimeFaculty("E104", "Omar Ali", "CST", 42000, 9)
        };

        System.out.println("=== Valid registrations ===");
        for (Employee employee : samples) {
            System.out.println(employee.getEmployeeId() + " added: " + system.addEmployee(employee));
        }

        System.out.println("\nDuplicate ID rejected without exception: "
                + system.addEmployee(new PartTimeFaculty("E103", "Duplicate Person", "CST", 30000, 6)));

        try {
            system.addEmployee(null);
        } catch (InvalidEmployeeException ex) {
            System.out.println("Caught expected invalid registration: " + ex.getMessage());
        }

        try {
            new PartTimeFaculty(null, "Null ID", "CST", 30000, 6);
        } catch (IllegalArgumentException ex) {
            System.out.println("Caught null ID at construction: " + ex.getMessage());
        }
        try {
            new PartTimeFaculty(" ", "Invalid ID", "CST", 30000, 6);
        } catch (IllegalArgumentException ex) {
            System.out.println("Caught blank ID at construction: " + ex.getMessage());
        }

        System.out.println("\nSuccessful lookup E102: " + system.getEmployeeById("E102"));
        System.out.println("Missing lookup E999: " + system.getEmployeeById("E999"));

        System.out.println("\\n=== Natural ordering (employee ID ascending) ===");
        for (Employee e : system.getEmployeesSortedNaturally()) System.out.println(e.getEmployeeId());
        System.out.println("\\n=== Pay comparator (pay descending, name ascending for ties) ===");
        for (Employee e : system.getEmployeesSortedByPay())
            System.out.printf("%s | $%.2f%n", e.getName(), e.calculatePay());

        System.out.println("\n=== Recursive display ===");
        system.displayEmployeesRecursive();
        System.out.printf("Recursive total payroll: $%.2f%n", system.calculateTotalPayrollRecursive());

        Employee searchTarget = new DepartmentManager("E101", "Different Object", "Other", 1, 0);
        System.out.println("Recursive search using same-ID object: " + system.findEmployeeRecursive(searchTarget));
        System.out.println("Recursive search missing object: "
                + system.findEmployeeRecursive(new PartTimeFaculty("E999", "Nobody", "CST", 1, 1)));

        System.out.println("\nCollection sizes before removal: "
                + system.getEmployees().size() + ", "
                + system.getUniqueEmployees().size() + ", "
                + system.getEmployeesById().size());
        System.out.println("Removed E102: " + system.removeEmployee("E102"));
        System.out.println("Lookup E102 after removal: " + system.getEmployeeById("E102"));
        System.out.println("Collection sizes after removal: "
                + system.getEmployees().size() + ", "
                + system.getUniqueEmployees().size() + ", "
                + system.getEmployeesById().size());

        System.out.println("\n=== Assignment 2 sorting and interface features retained ===");
        for (Employee e : system.getEmployeesSortedNaturally()) System.out.println(e.getEmployeeId());
        for (Employee e : system.getEmployeesSortedByPay()) System.out.println(e.getName() + " " + e.calculatePay());
        ArrayList<BonusEligible> bonuses = new ArrayList<>();
        for (Employee e : system.getEmployees()) if (e instanceof BonusEligible) bonuses.add((BonusEligible) e);
        for (BonusEligible b : bonuses) System.out.println("Bonus: " + b.calculateBonus());
    }
}
