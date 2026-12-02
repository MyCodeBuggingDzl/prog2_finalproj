public class LectureCourse extends Course {
    public LectureCourse(String courseCode, String title, String department,
                         int weeklyHours, int capacity) {
        super(courseCode, title, department, weeklyHours, capacity);
    }

    public LectureCourse(LectureCourse other) {
        super(other);
    }

    @Override
    public String getCourseType() { return "Lecture"; }
}