public abstract class FacultyMember extends Employee
        implements TeachingEligible
{
    private double teachingAllowance;

    public FacultyMember()
    {
        super();
        teachingAllowance = 0.0;
    }

    public FacultyMember(String employeeId, String name,
                         double baseSalary, double teachingAllowance)
    {
        super(employeeId, name, baseSalary);
        setTeachingAllowance(teachingAllowance);
    }

    public FacultyMember(FacultyMember other)
    {
        super(other);
        teachingAllowance = other.teachingAllowance;
    }

    public double getTeachingAllowance()
    {
        return teachingAllowance;
    }

    public void setTeachingAllowance(double teachingAllowance)
    {
        if (teachingAllowance < 0)
        {
            throw new IllegalArgumentException(
                    "Teaching allowance cannot be negative.");
        }

        this.teachingAllowance = teachingAllowance;
    }

    @Override
    public abstract int getMaximumTeachingHours();

    @Override
    public String toString()
    {
        return super.toString()
                + ", Teaching Allowance: " + teachingAllowance;
    }
}