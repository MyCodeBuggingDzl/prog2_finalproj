public class FullTimeFaculty extends FacultyMember
        implements BonusEligible
{
    private int courseLoad;

    public FullTimeFaculty()
    {
        super();
        courseLoad = 0;
    }

    public FullTimeFaculty(String employeeId, String name,
                           double baseSalary, double teachingAllowance,
                           int courseLoad)
    {
        super(employeeId, name, baseSalary, teachingAllowance);
        setCourseLoad(courseLoad);
    }

    public FullTimeFaculty(FullTimeFaculty other)
    {
        super(other);
        courseLoad = other.courseLoad;
    }

    public int getCourseLoad()
    {
        return courseLoad;
    }

    public void setCourseLoad(int courseLoad)
    {
        if (courseLoad < 0)
        {
            throw new IllegalArgumentException(
                    "Course load cannot be negative.");
        }

        this.courseLoad = courseLoad;
    }

    @Override
    public double calculatePay()
    {
        return getBaseSalary() + getTeachingAllowance()
                + (courseLoad * 2000.0);
    }

    @Override
    public int getMaximumTeachingHours()
    {
        return 18;
    }

    @Override
    public double calculateBonus()
    {
        return calculatePay() * 0.06;
    }

    @Override
    public String toString()
    {
        return super.toString() + ", Course Load: " + courseLoad;
    }
}