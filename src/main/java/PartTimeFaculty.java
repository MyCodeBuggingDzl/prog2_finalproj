public class PartTimeFaculty extends FacultyMember
{
    private double hourlyRate;
    private int hoursWorked;

    public PartTimeFaculty()
    {
        super();
        hourlyRate = 0.0;
        hoursWorked = 0;
    }

    public PartTimeFaculty(String employeeId, String name,
                           double baseSalary, double teachingAllowance,
                           double hourlyRate, int hoursWorked)
    {
        super(employeeId, name, baseSalary, teachingAllowance);
        setHourlyRate(hourlyRate);
        setHoursWorked(hoursWorked);
    }

    public PartTimeFaculty(PartTimeFaculty other)
    {
        super(other);
        hourlyRate = other.hourlyRate;
        hoursWorked = other.hoursWorked;
    }

    public double getHourlyRate()
    {
        return hourlyRate;
    }

    public void setHourlyRate(double hourlyRate)
    {
        if (hourlyRate < 0)
        {
            throw new IllegalArgumentException(
                    "Hourly rate cannot be negative.");
        }

        this.hourlyRate = hourlyRate;
    }

    public int getHoursWorked()
    {
        return hoursWorked;
    }

    public void setHoursWorked(int hoursWorked)
    {
        if (hoursWorked < 0)
        {
            throw new IllegalArgumentException(
                    "Hours worked cannot be negative.");
        }

        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculatePay()
    {
        return getBaseSalary() + (hourlyRate * hoursWorked);
    }

    @Override
    public int getMaximumTeachingHours()
    {
        return 9;
    }

    @Override
    public String toString()
    {
        return super.toString()
                + ", Hourly Rate: " + hourlyRate
                + ", Hours Worked: " + hoursWorked;
    }
}