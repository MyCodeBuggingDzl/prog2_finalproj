public class LabCourse extends Course{

    public LabCourse(String courseCode, String title, String department, int weeklyHours, int capacity) {
        super(courseCode, title, department, weeklyHours, capacity);
    }

    @Override
    public String getCourseType()
    {
        return "Lab";
    }
}
