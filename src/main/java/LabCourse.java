public class LabCourse extends Course {
    public LabCourse(String courseCode, String title, String department,
                     int weeklyHours, int capacity) {
        super(courseCode, title, department, weeklyHours, capacity);
    }

    public LabCourse(LabCourse other) {
        super(other);
    }

    @Override
    public String getCourseType() { return "Lab"; }
}