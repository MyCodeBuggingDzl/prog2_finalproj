public abstract class FacultyMember extends Employee implements TeachingEligible {
    private String department;

    public FacultyMember() { this("F000", "Unassigned Faculty", "Unassigned", 0.0); }

    public FacultyMember(String id, String name, String department, double annualSalary) {
        super(id, name, annualSalary);
        if (department == null || department.isBlank()) throw new IllegalArgumentException("Department cannot be blank.");
        this.department = department.trim();
    }

    public FacultyMember(FacultyMember other) {
        this(requireOther(other).getEmployeeId(), other.getName(), other.department, other.getBaseSalary());
    }

    private static FacultyMember requireOther(FacultyMember other) {
        if (other == null) throw new IllegalArgumentException("Source faculty member cannot be null.");
        return other;
    }

    public String getDepartment() { return department; }
    public void setDepartment(String department) {
        if (department == null || department.isBlank()) throw new IllegalArgumentException("Department cannot be blank.");
        this.department = department.trim();
    }

    @Override
    public double calculatePay() { return getBaseSalary() / 26.0; }

    @Override
    public String toString() { return super.toString() + " | Department: " + department; }
}