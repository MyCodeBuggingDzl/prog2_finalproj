public class FullTimeFaculty extends FacultyMember implements BonusEligible {
    private double teachingAllowance;

    public FullTimeFaculty() { this("FT000", "Unassigned Full-Time Faculty", "Unassigned", 0.0, 0.0); }

    public FullTimeFaculty(String id, String name, String department, double annualSalary) {
        this(id, name, department, annualSalary, 1500.0);
    }

    public FullTimeFaculty(String id, String name, String department,
                           double annualSalary, double teachingAllowance) {
        super(id, name, department, annualSalary);
        if (teachingAllowance < 0 || Double.isNaN(teachingAllowance) || Double.isInfinite(teachingAllowance)) throw new IllegalArgumentException("Teaching allowance must be finite and non-negative.");
        this.teachingAllowance = teachingAllowance;
    }

    public FullTimeFaculty(FullTimeFaculty other) {
        this(requireOther(other).getEmployeeId(), other.getName(), other.getDepartment(),
                other.getBaseSalary(), other.teachingAllowance);
    }

    private static FullTimeFaculty requireOther(FullTimeFaculty other) {
        if (other == null) throw new IllegalArgumentException("Source full-time faculty cannot be null.");
        return other;
    }

    public double getTeachingAllowance() { return teachingAllowance; }
    public void setTeachingAllowance(double amount) {
        if (amount < 0 || Double.isNaN(amount) || Double.isInfinite(amount)) {
            throw new IllegalArgumentException("Teaching allowance must be finite and non-negative.");
        }
        teachingAllowance = amount;
    }

    @Override
    public int getMaximumTeachingHours() { return 18; }

    @Override
    public double calculatePay() { return super.calculatePay() + teachingAllowance / 26.0; }

    @Override
    public double calculateBonus() { return calculatePay() * 0.05; }

    @Override
    public String toString() { return super.toString() + " | Teaching allowance: " + teachingAllowance; }
}