public class FacultyAvailability {
    private FacultyMember faculty;
    private String day;
    private int startMinute;
    private int minuteEnd;

    public FacultyAvailability(FacultyMember faculty, String day, int startMinute, int minuteEnd) {

        if (faculty == null)
        {
            throw new IllegalArgumentException("Faculty is empty");
        }
        if (day == null || day.isEmpty())
        {
            throw new IllegalArgumentException("Day is empty");
        }
        if (startMinute < 0 || minuteEnd > 60 * 24 || startMinute >= minuteEnd)
        {
            throw new IllegalArgumentException("Faculty unavailable");
        }
        this.faculty = faculty;
        this.day = day;
        this.startMinute = startMinute;
        this.minuteEnd = minuteEnd;
    }

    public FacultyMember getFaculty() {
        return faculty;
    }

    public String getDay() {
        return day;
    }

    public int getStartMinute() {
        return startMinute;
    }

    public int getMinuteEnd() {
        return minuteEnd;
    }

    public boolean conflictsWith (Course course)
    {
        if (course == null || course.getMeetingDay() == null)
        {
            return false;
        }

        return day.equalsIgnoreCase(course.getMeetingDay())
                && startMinute < course.getEndMinute()
                && minuteEnd > course.getStartMinute();
    }
}
