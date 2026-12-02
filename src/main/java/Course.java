import java.util.Objects;

public abstract class Course {
    private final String courseCode;
    private String title;
    private String department;
    private int weeklyHours;
    private int capacity;
    private String meetingDay;   // null when no meeting time is set
    private int startMinute;
    private int endMinute;

    public Course(String courseCode, String title, String department,
                  int weeklyHours, int capacity) {
        if (courseCode == null || courseCode.isBlank()) {
            throw new IllegalArgumentException("Course code cannot be blank.");
        }
        validateTitle(title);
        validateDepartment(department);
        validateWeeklyHours(weeklyHours);
        validateCapacity(capacity);
        this.courseCode = courseCode.trim();
        this.title = title.trim();
        this.department = department.trim();
        this.weeklyHours = weeklyHours;
        this.capacity = capacity;
    }

    public Course(Course other) {
        this(requireOther(other).courseCode, other.title, other.department,
                other.weeklyHours, other.capacity);
        if (other.hasMeetingTime()) {
            setMeetingTime(other.meetingDay, other.startMinute, other.endMinute);
        }
    }

    private static Course requireOther(Course other) {
        if (other == null) throw new IllegalArgumentException("Source course cannot be null.");
        return other;
    }

    private static void validateTitle(String title) {
        if (title == null || title.isBlank()) throw new IllegalArgumentException("Title cannot be blank.");
    }

    private static void validateDepartment(String department) {
        if (department == null || department.isBlank()) throw new IllegalArgumentException("Department cannot be blank.");
    }

    private static void validateWeeklyHours(int hours) {
        if (hours <= 0) throw new IllegalArgumentException("Weekly hours must be positive.");
    }

    private static void validateCapacity(int capacity) {
        if (capacity <= 0) throw new IllegalArgumentException("Capacity must be positive.");
    }

    public String getCourseCode() { return courseCode; }
    public String getTitle() { return title; }
    public String getDepartment() { return department; }
    public int getWeeklyHours() { return weeklyHours; }
    public int getCapacity() { return capacity; }
    public String getMeetingDay() { return meetingDay; }
    public int getStartMinute() { return startMinute; }
    public int getEndMinute() { return endMinute; }

    public void setTitle(String title) {
        validateTitle(title);
        this.title = title.trim();
    }

    public void setDepartment(String department) {
        validateDepartment(department);
        this.department = department.trim();
    }

    public void setWeeklyHours(int weeklyHours) {
        validateWeeklyHours(weeklyHours);
        this.weeklyHours = weeklyHours;
    }

    public void setCapacity(int capacity) {
        validateCapacity(capacity);
        this.capacity = capacity;
    }

    public void setMeetingTime(String meetingDay, int startMinute, int endMinute) {
        if (meetingDay == null || meetingDay.isBlank()) {
            throw new IllegalArgumentException("Meeting day cannot be blank.");
        }
        if (startMinute < 0 || startMinute >= 1440 // 60 mins x 24 hours
                || endMinute <= 0 || endMinute > 1440
                || startMinute >= endMinute) {
            throw new IllegalArgumentException("Invalid meeting time.");
        }
        this.meetingDay = meetingDay.trim();
        this.startMinute = startMinute;
        this.endMinute = endMinute;
    }

    public void clearMeetingTime() {
        meetingDay = null;
        startMinute = 0;
        endMinute = 0;
    }

    public boolean hasMeetingTime() { return meetingDay != null; }

    public boolean conflictsWith(Course other) {
        if (other == null || !hasMeetingTime() || !other.hasMeetingTime()) return false;
        if (!meetingDay.equalsIgnoreCase(other.meetingDay)) return false;
        return startMinute < other.endMinute && other.startMinute < endMinute;
    }

    public abstract String getCourseType();

    @Override
    public final boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Course)) return false;
        return Objects.equals(courseCode, ((Course) obj).courseCode);
    }

    @Override
    public final int hashCode() { return Objects.hash(courseCode); }

    @Override
    public String toString() {
        String text = getCourseType() + " | Code: " + courseCode + " | Title: " + title
                + " | Department: " + department + " | Weekly hours: " + weeklyHours
                + " | Capacity: " + capacity;
        if (hasMeetingTime()) text += " | Meets: " + meetingDay + " " + startMinute + "-" + endMinute;
        return text;
    }
}