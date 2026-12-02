public abstract class Manager extends Employee {
    private String department;
    private double bonusRate;

    public Manager() { this("M000", "Unassigned Manager", "Unassigned", 0.0, 0.0); }

    public Manager(String id, String name, String department,
                   double annualSalary, double bonusRate) {
        super(id, name, annualSalary);
        if (department == null || department.isBlank()) throw new IllegalArgumentException("Department cannot be blank.");
        if (bonusRate < 0 || bonusRate > 1 || Double.isNaN(bonusRate)) throw new IllegalArgumentException("Bonus rate must be between 0 and 1.");
        this.department = department.trim();
        this.bonusRate = bonusRate;
    }

    public Manager(Manager other) {
        this(requireOther(other).getEmployeeId(), other.getName(), other.department,
                other.getBaseSalary(), other.bonusRate);
    }

    private static Manager requireOther(Manager other) {
        if (other == null) throw new IllegalArgumentException("Source manager cannot be null.");
        return other;
    }

    public String getDepartment() { return department; }
    public double getBonusRate() { return bonusRate; }

    public void setDepartment(String department) {
        if (department == null || department.isBlank()) throw new IllegalArgumentException("Department cannot be blank.");
        this.department = department.trim();
    }

    public void setBonusRate(double bonusRate) {
        if (bonusRate < 0 || bonusRate > 1 || Double.isNaN(bonusRate)) {
            throw new IllegalArgumentException("Bonus rate must be between 0 and 1.");
        }
        this.bonusRate = bonusRate;
    }

    @Override
    public double calculatePay() { return getBaseSalary() / 26.0; }

    @Override
    public String toString() {
        return super.toString() + " | Department: " + department;
    }
}
