public class TeachingAssignment {
    private FacultyMember faculty;
    private Course course;
    private int weeklyHours;
    private String semester;

    public TeachingAssignment(FacultyMember faculty, Course course, int weeklyHours, String semester) {

        if (faculty == null || course == null)
        {
            throw new InvalidTeachingAssignmentException("Faculty and course empty");
        }
        if ( weeklyHours <= 0 || weeklyHours > course.getWeeklyHours())
        {
            throw new InvalidTeachingAssignmentException("Teaching hours wrong");
        }
        if ( weeklyHours > faculty.getMaximumTeachingHours())
        {
            throw new InvalidTeachingAssignmentException(" Faculty limit exceeded");
        }
        if (semester == null || semester.isEmpty())
        {
            throw new InvalidTeachingAssignmentException("Semester is empty");
        }

        this.faculty = faculty;
        this.course = course;
        this.weeklyHours = weeklyHours;
        this.semester = semester;
    }

    public FacultyMember getFaculty() {
        return faculty;
    }

    public Course getCourse() {
        return course;
    }

    public int getWeeklyHours() {
        return weeklyHours;
    }

    public String getSemester() {
        return semester;
    }
}


