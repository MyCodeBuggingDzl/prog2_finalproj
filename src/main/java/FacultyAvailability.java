public class FacultyAvailability {
    private final FacultyMember faculty;
    private final String day;
    private final int startMinute;
    private final int minuteEnd;

    public FacultyAvailability(FacultyMember faculty, String day, int startMinute, int minuteEnd) {
        if (faculty == null) throw new IllegalArgumentException("Faculty cannot be null.");
        if (day == null || day.isBlank()) throw new IllegalArgumentException("Day cannot be blank.");
        if (startMinute < 0 || minuteEnd > 1440 || startMinute >= minuteEnd) {
            throw new IllegalArgumentException("Invalid unavailable interval.");
        }
        this.faculty = faculty;
        this.day = day.trim();
        this.startMinute = startMinute;
        this.minuteEnd = minuteEnd;
    }

    public FacultyMember getFaculty() { return faculty; }
    public String getDay() { return day; }
    public int getStartMinute() { return startMinute; }
    public int getMinuteEnd() { return minuteEnd; }

    public boolean conflictsWith(Course course) {
        if (course == null || !course.hasMeetingTime()) return false;
        return day.equalsIgnoreCase(course.getMeetingDay())
                && startMinute < course.getEndMinute()
                && minuteEnd > course.getStartMinute();
    }

    @Override
    public String toString() {
        return faculty.getEmployeeId() + " unavailable " + day + " " + startMinute + "-" + minuteEnd;
    }
}