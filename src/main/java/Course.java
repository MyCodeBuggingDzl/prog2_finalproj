public abstract class Course
{
    private String courseCode;
    private String title;
    private String department;
    private int weeklyHours;
    private int capacity;
    private String meetingDay;
    private int startMinute;
    private int endMinute;

    /**
     * Creates a course.
     */
    public Course(String courseCode, String title, String department,
                  int weeklyHours, int capacity)
    {
        if (courseCode == null || courseCode.isEmpty())
        {
            throw new IllegalArgumentException("Course code empty");
        }

        if (title == null || title.isEmpty())
        {
            throw new IllegalArgumentException("Title is empty");
        }

        if (department == null || department.isEmpty())
        {
            throw new IllegalArgumentException("Department is empty");
        }

        if (weeklyHours <= 0 || capacity <= 0)
        {
            throw new IllegalArgumentException(
                    "Hours and capacity needs to be positive");
        }

        this.courseCode = courseCode;
        this.title = title;
        this.department = department;
        this.weeklyHours = weeklyHours;
        this.capacity = capacity;
    }

    /**
     * Copy constructor.
     */
    public Course(Course other)
    {
        this(other.courseCode, other.title, other.department,
                other.weeklyHours, other.capacity);

        if (other.meetingDay != null)
        {
            setMeetingTime(other.meetingDay,
                    other.startMinute, other.endMinute);
        }
    }

    public String getCourseCode()
    {
        return courseCode;
    }

    public String getTitle()
    {
        return title;
    }

    public String getDepartment()
    {
        return department;
    }

    public int getWeeklyHours()
    {
        return weeklyHours;
    }

    public int getCapacity()
    {
        return capacity;
    }

    public String getMeetingDay()
    {
        return meetingDay;
    }

    public int getStartMinute()
    {
        return startMinute;
    }

    public int getEndMinute()
    {
        return endMinute;
    }

    /**
     * Sets the meeting day and time.
     */
    public void setMeetingTime(String meetingDay,
                               int startMinute, int endMinute)
    {
        if (meetingDay == null || meetingDay.isEmpty())
        {
            throw new IllegalArgumentException("Meeting day is empty");
        }

        if (startMinute < 0 || startMinute >= 1440
                || endMinute <= 0 || endMinute > 1440
                || startMinute >= endMinute)
        {
            throw new IllegalArgumentException("Invalid meeting time");
        }

        this.meetingDay = meetingDay;
        this.startMinute = startMinute;
        this.endMinute = endMinute;
    }

    /**
     * Checks whether a meeting time has been assigned.
     */
    public boolean hasMeetingTime()
    {
        return meetingDay != null;
    }

    /**
     * Checks whether this course conflicts with another course.
     */
    public boolean conflictsWith(Course other)
    {
        if (other == null || !hasMeetingTime()
                || !other.hasMeetingTime())
        {
            return false;
        }

        if (!meetingDay.equalsIgnoreCase(other.meetingDay))
        {
            return false;
        }

        return startMinute < other.endMinute
                && other.startMinute < endMinute;
    }

    /**
     * Returns the course type.
     */
    public abstract String getCourseType();
}