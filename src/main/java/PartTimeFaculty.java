public class PartTimeFaculty extends FacultyMember {
    private int weeklyHours;

    public PartTimeFaculty() { this("PT000", "Unassigned Part-Time Faculty", "Unassigned", 0.0, 0); }

    public PartTimeFaculty(String id, String name, String department, double annualSalary) {
        this(id, name, department, annualSalary, 9);
    }

    public PartTimeFaculty(String id, String name, String department,
                           double annualSalary, int weeklyHours) {
        super(id, name, department, annualSalary);
        if (weeklyHours < 0) throw new IllegalArgumentException("Weekly hours cannot be negative.");
        this.weeklyHours = weeklyHours;
    }

    public PartTimeFaculty(PartTimeFaculty other) {
        this(requireOther(other).getEmployeeId(), other.getName(), other.getDepartment(),
                other.getBaseSalary(), other.weeklyHours);
    }

    private static PartTimeFaculty requireOther(PartTimeFaculty other) {
        if (other == null) throw new IllegalArgumentException("Source part-time faculty cannot be null.");
        return other;
    }

    public int getWeeklyHours() { return weeklyHours; }
    public void setWeeklyHours(int hours) {
        if (hours < 0) throw new IllegalArgumentException("Weekly hours cannot be negative.");
        weeklyHours = hours;
    }

    @Override
    public int getMaximumTeachingHours() { return 9; }

    @Override
    public double calculatePay() {
        if (weeklyHours == 0) return 0.0;
        return getBaseSalary() / 26.0 * weeklyHours / 9.0;
    }

    @Override
    public String toString() { return super.toString() + " | Weekly hours: " + weeklyHours; }
}