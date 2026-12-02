import java.util.Objects;

/** One faculty member teaching some weekly hours of one course in one semester. */
public class TeachingAssignment {
    private final FacultyMember faculty;
    private final Course course;
    private final int weeklyHours;
    private final String semester;

    public TeachingAssignment(FacultyMember faculty, Course course, int weeklyHours, String semester) {
        if (faculty == null) throw new InvalidTeachingAssignmentException("Faculty cannot be null.");
        if (course == null) throw new InvalidTeachingAssignmentException("Course cannot be null.");
        if (weeklyHours <= 0 || weeklyHours > course.getWeeklyHours()) {
            throw new InvalidTeachingAssignmentException("Teaching hours must be positive and not exceed the course hours.");
        }
        if (weeklyHours > faculty.getMaximumTeachingHours()) {
            throw new InvalidTeachingAssignmentException("Faculty maximum teaching hours exceeded.");
        }
        if (semester == null || semester.isBlank()) {
            throw new InvalidTeachingAssignmentException("Semester cannot be blank.");
        }
        this.faculty = faculty;
        this.course = course;
        this.weeklyHours = weeklyHours;
        this.semester = semester.trim();
    }

    public FacultyMember getFaculty() { return faculty; }
    public Course getCourse() { return course; }
    public int getWeeklyHours() { return weeklyHours; }
    public String getSemester() { return semester; }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof TeachingAssignment)) return false;
        TeachingAssignment other = (TeachingAssignment) obj;
        return faculty.equals(other.faculty) && course.equals(other.course)
                && semester.equalsIgnoreCase(other.semester);
    }

    @Override
    public int hashCode() { return Objects.hash(faculty, course, semester.toLowerCase()); }

    @Override
    public String toString() {
        return faculty.getName() + " (" + faculty.getEmployeeId() + ") -> "
                + course.getCourseCode() + " | " + weeklyHours + "h | " + semester;
    }
}