public class DepartmentManager extends Manager implements BonusEligible {
    private int teamSize;

    public DepartmentManager() { this("D000", "Unassigned Department Manager", "Unassigned", 0.0, 0.0, 0); }

    public DepartmentManager(String id, String name, String department,
                             double annualSalary, double bonusRate) {
        this(id, name, department, annualSalary, bonusRate, 5);
    }

    public DepartmentManager(String id, String name, String department,
                             double annualSalary, double bonusRate, int teamSize) {
        super(id, name, department, annualSalary, bonusRate);
        if (teamSize < 0) throw new IllegalArgumentException("Team size cannot be negative.");
        this.teamSize = teamSize;
    }

    public DepartmentManager(DepartmentManager other) {
        this(requireOther(other).getEmployeeId(), other.getName(), other.getDepartment(),
                other.getBaseSalary(), other.getBonusRate(), other.teamSize);
    }

    private static DepartmentManager requireOther(DepartmentManager other) {
        if (other == null) throw new IllegalArgumentException("Source department manager cannot be null.");
        return other;
    }

    public int getTeamSize() { return teamSize; }

    @Override
    public double calculateBonus() { return getBaseSalary() * getBonusRate(); }
    public void setTeamSize(int teamSize) {
        if (teamSize < 0) throw new IllegalArgumentException("Team size cannot be negative.");
        this.teamSize = teamSize;
    }

    @Override
    public String toString() { return super.toString() + " | Team size: " + teamSize; }
}
